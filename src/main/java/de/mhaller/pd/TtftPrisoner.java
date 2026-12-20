package de.mhaller.pd;

/**
 * Two Tits for Tat (TTFT): like {@link TitForTatPrisoner}, but every
 * defection of the opponent is answered with two retaliating defections
 * (doubled retaliation).
 *
 * <p>
 * Naming note: do not confuse this strategy with
 * {@link TwoTitsForTatPrisoner}, which implements the tolerant
 * <em>Tit for Two Tats</em> (TFTT) — the one that forgives a single
 * defection. TTFT is the aggressive sibling: it doubles its punishment.
 * </p>
 *
 * @author Mike Haller
 */
public class TtftPrisoner extends AbstractPrisoner {

	/** Number of retaliating defections per opponent defection. */
	public static final int RETALIATION_ROUNDS = 2;

	/** Remaining retaliating defections. */
	private int defectLeft;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the first round and after the opponent's cooperation;
	 * after the opponent's defection it defects
	 * {@link #RETALIATION_ROUNDS} times. A defection arriving during the
	 * retaliation restarts the doubled response.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (defectLeft > 0) {
			defectLeft--;
			return Answer.Defect;
		}
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.Defect) {
			defectLeft = RETALIATION_ROUNDS - 1;
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

}
