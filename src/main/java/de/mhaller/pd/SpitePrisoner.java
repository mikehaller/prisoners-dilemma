package de.mhaller.pd;

/**
 * A prisoner that cooperates until the opponent has betrayed it at least
 * once, and defects for the rest of the game afterwards.
 *
 * <p>
 * Once burned, always burned: the first defection of the opponent is
 * remembered forever and switches this prisoner into permanent defection
 * mode.
 * </p>
 *
 * @author Mike Haller
 */
public class SpitePrisoner extends AbstractPrisoner {

	private boolean betrayed = false;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns {@link Answer#Defect} from the round after the opponent's
	 * first betrayal onwards, {@link Answer#Cooperate} otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.Defect)
			betrayed = true;
		if (betrayed)
			return Answer.Defect;
		return Answer.Cooperate;
	}

}