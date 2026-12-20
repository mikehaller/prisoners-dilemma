package de.mhaller.pd;

/**
 * A spiteful prisoner: it defects unless the opponent recently
 * cooperated.
 *
 * <p>
 * Concretely, it cooperates only in response to the opponent's last
 * {@link Answer#Cooperate} and defects otherwise — including in the very
 * first round, when there is no history yet. Unlike
 * {@link PunisherPrisoner} it does not hold grudges forever: as soon as
 * the opponent cooperates again, Spite forgives and cooperates too.
 * </p>
 *
 * @author Mike Haller
 */
public class SpitePrisoner extends AbstractPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns {@link Answer#Cooperate} if the opponent's last answer was
	 * {@link Answer#Cooperate}, {@link Answer#Defect} otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.Cooperate)
			return Answer.Cooperate;
		return Answer.Defect;
	}

}