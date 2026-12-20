package de.mhaller.pd;

/**
 * Omega Tit for Tat (OTFT / &Omega;TFT): finished second in the 2005
 * reprise of Axelrod's iterated Prisoner's Dilemma tournament.
 *
 * <p>
 * It starts with a cooperation and then plays
 * {@link TitForTatPrisoner}, while tracking two properties of the
 * opponent:
 * </p>
 * <ul>
 * <li><b>Randomness</b>: every change of the opponent's move (compared
 * to its previous move) increases the randomness counter. Once the
 * counter exceeds {@link #DEFAULT_RANDOMNESS_THRESHOLD}, the opponent is
 * considered random and this prisoner plays {@link AlwaysDefectPrisoner}
 * from then on.</li>
 * <li><b>Deadlock</b>: a round of mutual defection is a deadlock. After
 * a deadlock this prisoner plays one extra cooperation in order to
 * recover from it (plain TFT would defect again there).</li>
 * </ul>
 *
 * @author Mike Haller
 */
public class OmegaTitForTatPrisoner extends AbstractPrisoner {

	/**
	 * Number of opponent move changes tolerated before the opponent is
	 * declared random.
	 */
	public static final int DEFAULT_RANDOMNESS_THRESHOLD = 30;

	private final int randomnessThreshold;

	private int randomness;

	private Answer lastOpponentMove = Answer.None;

	private Answer myLast = Answer.None;

	private boolean condemned;

	/**
	 * Creates a prisoner with the {@link #DEFAULT_RANDOMNESS_THRESHOLD}.
	 */
	public OmegaTitForTatPrisoner() {
		this(DEFAULT_RANDOMNESS_THRESHOLD);
	}

	/**
	 * @param randomnessThreshold
	 *            number of opponent move changes tolerated before the
	 *            opponent is declared random
	 * @throws IllegalArgumentException
	 *             if the threshold is smaller than zero
	 */
	public OmegaTitForTatPrisoner(int randomnessThreshold) {
		if (randomnessThreshold < 0)
			throw new IllegalArgumentException(
					"threshold must be >= 0: " + randomnessThreshold);
		this.randomnessThreshold = randomnessThreshold;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Plays tit-for-tat with deadlock recovery, or unconditional
	 * defection once the opponent has been declared random.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (condemned) {
			myLast = Answer.Defect;
			return Answer.Defect;
		}
		Answer choice;
		if (getLastOpponentsAnswer() == Answer.None)
			choice = Answer.Cooperate;
		else if (wasDeadlock()) {
			// escape the deadlock with one extra cooperation
			choice = Answer.Cooperate;
		} else if (getLastOpponentsAnswer() == Answer.Defect)
			choice = Answer.Defect;
		else
			choice = Answer.Cooperate;
		myLast = choice;
		return choice;
	}

	/**
	 * A deadlock is a round of mutual defection: we defected in the last
	 * round (because the opponent defected before that) and the opponent
	 * defected again.
	 */
	private boolean wasDeadlock() {
		return myLast == Answer.Defect
				&& getLastOpponentsAnswer() == Answer.Defect;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Updates the randomness counter whenever the opponent changes its
	 * move.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentMove != Answer.None
				&& lastOpponentsAnswer != lastOpponentMove)
			randomness++;
		if (randomness > randomnessThreshold)
			condemned = true;
		lastOpponentMove = lastOpponentsAnswer;
	}

}
