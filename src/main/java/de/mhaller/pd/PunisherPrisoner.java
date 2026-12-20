package de.mhaller.pd;

/**
 * A prisoner that cooperates until the opponent has betrayed it once, and
 * defects for the rest of the game afterwards.
 *
 * <p>
 * This is the strategy known in the literature as <em>GRIM</em> or
 * <em>Trigger</em> (see the Stanford Encyclopedia of Philosophy's strategy
 * table): cooperate until betrayed once, then defect for the rest of the
 * game.
 * </p>
 *
 * <p>
 * The original version of this strategy additionally tried to return to
 * cooperation whenever {@code myScore > opponentScore}. That logic was
 * never compilable (the fields did not exist) and is fundamentally
 * impossible anyway: a prisoner only observes its own answers and the
 * opponent's answers, never the opponent's sentences. It has been dropped
 * in favor of the pure "punish once, then defect forever" behavior.
 * </p>
 *
 * @author Mike Haller
 */
public class PunisherPrisoner extends AbstractPrisoner {

	private Mode mode = Mode.Cooperator;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Switches to {@link Mode#Defector} as soon as the opponent's last
	 * answer was {@link Answer#Defect}, then defects for every remaining
	 * round.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.Defect)
			mode = Mode.Defector;

		return mode == Mode.Cooperator ? Answer.Cooperate : Answer.Defect;
	}

}
