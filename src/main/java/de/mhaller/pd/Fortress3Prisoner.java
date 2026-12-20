package de.mhaller.pd;

/**
 * Fortress3: a group strategy that recognizes kin by the sequence
 * D, D, C.
 *
 * <p>
 * Against recognized kin it cooperates until the opponent defects, and
 * defects afterwards for the rest of the game. Against non-kin it
 * defects; whenever the opponent has defected on two consecutive moves,
 * it offers one cooperation (to test whether the opponent is actually
 * attacking or merely noisy), and then resumes its defections.
 * </p>
 *
 * @author Mike Haller
 */
public class Fortress3Prisoner extends AbstractPrisoner {

	private static final Answer[] HANDSHAKE = { Answer.Defect,
			Answer.Defect, Answer.Cooperate };

	private int round;

	private boolean kin;

	private boolean mismatched;

	private boolean grim;

	private int consecutiveOpponentDefections;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the handshake sequence D, D, C and then applies the kin or
	 * non-kin behaviour.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < HANDSHAKE.length) {
			Answer answer = HANDSHAKE[round];
			round++;
			return answer;
		}
		if (kin) {
			if (grim)
				return Answer.Defect;
			return getLastOpponentsAnswer() == Answer.Defect ? Answer
					.Defect : Answer.Cooperate;
		}
		// non-kin: defect, but offer one cooperation after the opponent
		// has defected twice in a row.
		if (consecutiveOpponentDefections >= 2) {
			consecutiveOpponentDefections = 0;
			return Answer.Cooperate;
		}
		return Answer.Defect;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Compares the opponent's opening moves with the handshake sequence
	 * and tracks consecutive defections of the opponent.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (!mismatched && round <= HANDSHAKE.length) {
			int index = round - 1;
			if (lastOpponentsAnswer != HANDSHAKE[index])
				mismatched = true;
			else if (round == HANDSHAKE.length)
				kin = true;
		}
		if (lastOpponentsAnswer == Answer.Defect)
			consecutiveOpponentDefections++;
		else if (lastOpponentsAnswer == Answer.Cooperate)
			consecutiveOpponentDefections = 0;
		if (kin && getLastOpponentsAnswer() == Answer.Defect)
			grim = true;
	}

}
