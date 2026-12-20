package de.mhaller.pd;

/**
 * Hard Majority (HM): the hostile cousin of {@link GoByMajorityPrisoner}
 * (which is known as <em>Soft Majority</em>, SM): it defects on the first
 * move and thereafter defects as long as the number of the opponent's
 * defections is greater than or equal to the number of cooperations —
 * ties go to defection, over lifetime counts (no sliding window).
 *
 * @author Mike Haller
 */
public class HardMajorityPrisoner extends AbstractPrisoner {

	private int cooperations;

	private int defections;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Defects in the first round; afterwards defects while the opponent's
	 * defection count is greater than or equal to its cooperation count,
	 * and cooperates otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Defect;
		return defections >= cooperations ? Answer.Defect : Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Counts the opponent's answers over the whole game.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Cooperate)
			cooperations++;
		else if (lastOpponentsAnswer == Answer.Defect)
			defections++;
	}

}
