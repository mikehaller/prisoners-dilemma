package de.mhaller.pd;

/**
 * A prisoner that always betrays, i.e. always defects. Known as AllD
 * (AllDefect) in the strategy catalogs of the literature.
 *
 * <p>
 * The risk-averse choice of the game: it can never be exploited, though it
 * earns nothing against other defectors.
 * </p>
 *
 * @author Mike Haller
 */
public class AlwaysDefectPrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Always returns {@link Answer#Defect}.
	 * </p>
	 */
	@Override
	public Answer choice() {
		return Answer.Defect;
	}

}
