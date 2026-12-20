package de.mhaller.pd;

/**
 * A prisoner that cooperates on the first round and afterwards simply
 * mirrors the opponent's last move (tit-for-tat).
 *
 * <p>
 * The strategy that won Axelrod's famous tournaments: nice (never defects
 * first), retaliating and forgiving.
 * </p>
 *
 * @author Mike Haller
 */
public class TitForTatPrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates if no round has been played yet, otherwise copies the
	 * opponent's last answer.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Cooperate;
		return getLastOpponentsAnswer();
	}

}
