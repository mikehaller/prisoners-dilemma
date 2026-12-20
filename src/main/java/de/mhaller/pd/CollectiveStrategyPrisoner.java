package de.mhaller.pd;

/**
 * Collective Strategy (CS): a group strategy that plays C and D on the
 * first two moves. If the opponent played the same moves (C and D), it
 * continues with {@link TitForTatPrisoner}; otherwise it plays
 * {@link AlwaysDefectPrisoner} for the rest of the game.
 *
 * @author Mike Haller
 */
public class CollectiveStrategyPrisoner extends AbstractPrisoner {

	private static final Answer[] HANDSHAKE = { Answer.Cooperate,
			Answer.Defect };

	private int round;

	private boolean kin;

	private boolean mismatched;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays the handshake sequence C, D; afterwards tit-for-tat against
	 * recognized kin and unconditional defection otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (round < HANDSHAKE.length) {
			Answer answer = HANDSHAKE[round];
			round++;
			return answer;
		}
		if (!kin)
			return Answer.Defect;
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.None)
			return Answer.Cooperate;
		return last == Answer.Defect ? Answer.Defect : Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Compares the opponent's opening moves with the handshake sequence.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (mismatched || round > HANDSHAKE.length)
			return;
		int index = round - 1;
		if (lastOpponentsAnswer != HANDSHAKE[index])
			mismatched = true;
		else if (round == HANDSHAKE.length)
			kin = true;
	}

}
