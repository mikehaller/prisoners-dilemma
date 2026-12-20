package de.mhaller.pd;

/**
 * A prisoner with a limited grudge: the bridge between
 * {@link PunisherPrisoner} (never forgives) and {@link SpitePrisoner}
 * (forgives immediately within a window).
 *
 * <p>
 * It plays tit-for-tat, but whenever the opponent defects, this prisoner
 * holds a grudge and defects for the next {@link #DEFAULT_GRUDGE_ROUNDS}
 * rounds — after which it is willing to cooperate again if the opponent
 * does.
 * </p>
 *
 * @author Mike Haller
 */
public class LimitedGrudgePrisoner extends AbstractPrisoner {

	/** Number of rounds of defection served after a betrayal. */
	public static final int DEFAULT_GRUDGE_ROUNDS = 3;

	private final int grudgeRounds;

	private int grudgeLeft;

	/**
	 * Creates a limited-grudge prisoner with the
	 * {@link #DEFAULT_GRUDGE_ROUNDS}.
	 */
	public LimitedGrudgePrisoner() {
		this(DEFAULT_GRUDGE_ROUNDS);
	}

	/**
	 * @param grudgeRounds
	 *            the number of rounds of defection served after a betrayal
	 * @throws IllegalArgumentException
	 *             if the grudge length is negative
	 */
	public LimitedGrudgePrisoner(int grudgeRounds) {
		if (grudgeRounds < 0)
			throw new IllegalArgumentException("grudgeRounds must be >= 0: "
					+ grudgeRounds);
		this.grudgeRounds = grudgeRounds;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Defects while a grudge is active (decrementing it), otherwise plays
	 * tit-for-tat.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (grudgeLeft > 0) {
			grudgeLeft--;
			return Answer.Defect;
		}
		if (getLastOpponentsAnswer() == Answer.Defect)
			return Answer.Defect;
		return Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * A defection of the opponent (re)starts the grudge.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Defect)
			grudgeLeft = grudgeRounds;
	}

}
