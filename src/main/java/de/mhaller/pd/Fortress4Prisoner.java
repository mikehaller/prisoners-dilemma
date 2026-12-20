package de.mhaller.pd;

/**
 * Fortress4: like {@link Fortress3Prisoner}, but kin are recognized by
 * the sequence D, D, D, C. Non-kin are punished until the opponent has
 * defected on <em>three</em> consecutive moves, after which one
 * cooperation is offered before the defections resume.
 *
 * @author Mike Haller
 */
public class Fortress4Prisoner extends AbstractPrisoner {

	private static final Answer[] HANDSHAKE = { Answer.Defect,
			Answer.Defect, Answer.Defect, Answer.Cooperate };

	/** Consecutive opponent defections that trigger the test move. */
	public static final int PATIENCE = 3;

	private int round;

	private boolean kin;

	private boolean mismatched;

	private boolean grim;

	private int consecutiveOpponentDefections;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the handshake sequence D, D, D, C and then applies the kin
	 * or non-kin behaviour.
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
			return getLastOpponentsAnswer() == Answer.Defect
					? Answer.Defect
					: Answer.Cooperate;
		}
		if (consecutiveOpponentDefections >= PATIENCE) {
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
