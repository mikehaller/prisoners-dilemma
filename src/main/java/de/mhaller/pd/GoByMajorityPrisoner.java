package de.mhaller.pd;

/**
 * A prisoner that cooperates if it has been exploited more often by the
 * opponent than it has exploited the opponent, and defects otherwise
 * (ties go to cooperation). Known as Soft Majority (SM) in the strategy
 * catalogs of the literature.
 *
 * <p>
 * The running tally is simply the count of each answer the opponent has
 * given so far.
 * </p>
 *
 * @author Mike Haller
 */
public class GoByMajorityPrisoner extends AbstractPrisoner {

	private int[] count = new int[Answer.values().length];

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Records the opponent's last answer and decides via
	 * {@link #calcAnswer()}.
	 * </p>
	 */
	@Override
	public Answer choice() {
		record(getLastOpponentsAnswer());
		return calcAnswer();
	}

	/**
	 * Decides this prisoner's next answer from the recorded answer counts.
	 *
	 * @return {@link Answer#Cooperate} if cooperation outweighs defection
	 *         (or in case of a tie), {@link Answer#Defect} if the opponent
	 *         has defected more often than cooperated so far
	 */
	private Answer calcAnswer() {
		if (count[Answer.Cooperate.ordinal()] > count[Answer.Defect.ordinal()]) {
			return Answer.Cooperate;
		}
		if (count[Answer.Cooperate.ordinal()] < count[Answer.Defect.ordinal()]) {
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

	/**
	 * Adds one occurrence of the given answer to the tally.
	 *
	 * @param answer
	 *            the opponent's answer to record
	 */
	private void record(Answer answer) {
		count[answer.ordinal()]++;
	}

}
