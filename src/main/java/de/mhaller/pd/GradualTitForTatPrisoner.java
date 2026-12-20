package de.mhaller.pd;

/**
 * Gradual tit-for-tat (SEP: GrdTFT, also known simply as Gradual):
 * tit-for-tat whose retaliation is
 * gradual instead of immediate and permanent.
 *
 * <p>
 * Two differences from {@link TitForTatPrisoner}:
 * </p>
 * <ol>
 * <li>the string of punishing defection responses grows with each
 * additional defection by the opponent (a first betrayal is answered with
 * one defection; if the opponent keeps defecting, the string is extended),
 * and</li>
 * <li>after a string of defections has been served, this prisoner
 * apologises for it by cooperating in the subsequent
 * {@link #APOLOGY_ROUNDS} rounds.</li>
 * </ol>
 *
 * @author Mike Haller
 */
public class GradualTitForTatPrisoner extends AbstractPrisoner {

	/** Number of apology (cooperation) rounds after a punishment string. */
	public static final int APOLOGY_ROUNDS = 2;

	/** Remaining defections of the current punishment string. */
	private int punishLeft;

	/** Remaining apology rounds after the current punishment string. */
	private int apologizeLeft;

	/** Consecutive defections by the opponent, used to size the string. */
	private int streak;

	private boolean punishing;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Serves the punishment string round by round, then apologises for
	 * {@link #APOLOGY_ROUNDS} rounds, then plays tit-for-tat. A defection
	 * of the opponent that arrives while a string is active extends the
	 * string by one round.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (apologizeLeft > 0) {
			apologizeLeft--;
			return Answer.Cooperate;
		}
		if (punishing && punishLeft == 0) {
			// string served: apologise
			punishing = false;
			apologizeLeft = APOLOGY_ROUNDS - 1;
			return Answer.Cooperate;
		}
		if (punishLeft > 0) {
			punishLeft--;
			return Answer.Defect;
		}
		if (getLastOpponentsAnswer() == Answer.Defect) {
			// start a punishment string sized by the opponent's streak
			punishing = true;
			punishLeft = Math.max(streak, 1) - 1;
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Tracks the opponent's consecutive defections; a defection arriving
	 * during an active punishment string extends it.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Defect) {
			streak++;
			if (punishing)
				punishLeft++;
		} else {
			streak = 0;
		}
	}

}
