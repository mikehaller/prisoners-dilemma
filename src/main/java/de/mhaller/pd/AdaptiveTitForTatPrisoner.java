package de.mhaller.pd;

/**
 * Adaptive Tit for Tat (ATFT): estimates from the opponent's history how
 * cooperative the opponent is and plays accordingly.
 *
 * <p>
 * A continuous variable {@code world} in [0, 1] tracks the estimated
 * cooperativeness of the opponent. After every answer of the opponent it
 * is adapted with the rate {@code r} towards 1 (cooperation observed) or
 * 0 (defection observed):
 * </p>
 *
 * <pre>
 * world = world + r * (1 - world)   // opponent cooperated
 * world = world + r * (0 - world)   // opponent defected
 * </pre>
 *
 * <p>
 * The prisoner cooperates while {@code world >= 0.5} and defects
 * otherwise. It starts with {@code world = 0.5}, hence its first move is
 * a cooperation.
 * </p>
 *
 * @author Mike Haller
 */
public class AdaptiveTitForTatPrisoner extends AbstractPrisoner {

	/** Default adaptation rate. */
	public static final double DEFAULT_ADAPTATION_RATE = 0.2;

	private final double rate;

	private double world;

	/**
	 * Creates a prisoner with the {@link #DEFAULT_ADAPTATION_RATE}.
	 */
	public AdaptiveTitForTatPrisoner() {
		this(DEFAULT_ADAPTATION_RATE);
	}

	/**
	 * @param rate
	 *            adaptation rate in (0, 1]
	 * @throws IllegalArgumentException
	 *             if the rate is outside (0, 1]
	 */
	public AdaptiveTitForTatPrisoner(double rate) {
		if (rate <= 0 || rate > 1)
			throw new IllegalArgumentException(
					"rate must be in (0, 1]: " + rate);
		this.rate = rate;
		this.world = 0.5;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates while {@code world >= 0.5}, defects otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		return world >= 0.5 ? Answer.Cooperate : Answer.Defect;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Adapts {@code world} towards the opponent's last answer.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Cooperate)
			world = world + rate * (1 - world);
		else if (lastOpponentsAnswer == Answer.Defect)
			world = world + rate * (0 - world);
	}

}
