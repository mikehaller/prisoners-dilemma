package de.mhaller.pd;

/**
 * An adaptive tit-for-tat in the spirit of the Tasaki tournament entry:
 * it plays {@link TitForTatPrisoner} during an observation phase and
 * permanently switches to defection if the opponent proved unreliable.
 *
 * <p>
 * Concretely: it plays TitForTat for the first {@link #OBSERVATION_ROUNDS}
 * rounds while counting the opponent's defections. If the opponent defected
 * in more than half of the observed rounds, this prisoner condemns the
 * opponent and defects for the rest of the game; otherwise it keeps playing
 * TitForTat.
 * </p>
 *
 * @author Mike Haller
 */
public class TasakiPrisoner extends AbstractPrisoner {

	/** Number of rounds spent observing the opponent before judging it. */
	public static final int OBSERVATION_ROUNDS = 10;

	private int roundsPlayed;
	private int opponentDefections;
	private boolean condemned;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays TitForTat until the observation phase ends; if the opponent
	 * defected in more than half of the observed rounds, defects from then
	 * on.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (condemned)
			return Answer.Defect;

		roundsPlayed++;
		if (roundsPlayed >= OBSERVATION_ROUNDS)
			condemned = opponentDefections * 2 > OBSERVATION_ROUNDS;

		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Cooperate;
		return getLastOpponentsAnswer();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Counts the opponent's defections during the observation phase.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Defect)
			opponentDefections++;
	}

}
