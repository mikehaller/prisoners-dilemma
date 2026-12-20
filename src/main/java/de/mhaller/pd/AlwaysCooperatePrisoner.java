package de.mhaller.pd;

/**
 * A prisoner that always stays silent, i.e. always cooperates. Known
 * as AllC (AllCooperate) in the strategy catalogs of the literature.
 *
 * <p>
 * The purest (and most exploited) strategy of the game: against a permanent
 * defector it serves the full charge in every round.
 * </p>
 *
 * @author Mike Haller
 */
public class AlwaysCooperatePrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Always returns {@link Answer#Cooperate}.
	 * </p>
	 */
	@Override
	public Answer choice() {
		return Answer.Cooperate;
	}

}
