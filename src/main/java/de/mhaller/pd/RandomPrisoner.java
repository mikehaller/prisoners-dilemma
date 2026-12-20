package de.mhaller.pd;

import java.util.Random;

/**
 * A prisoner that cooperates and defects with equal probability,
 * independently in every round.
 *
 * <p>
 * By default the behaviour is non-deterministic. Set the system property
 * {@code pd.seed} to a long value (e.g. {@code -Dpd.seed=42}) to make this
 * strategy — and hence the benchmark — reproducible.
 * </p>
 *
 * @author Mike Haller
 */
public class RandomPrisoner extends AbstractPrisoner{

	/**
	 * Set the system property "pd.seed" to make this strategy deterministic,
	 * e.g. -Dpd.seed=42. Without it, behavior is non-deterministic.
	 */
	private final Random rnd = createRandom();

	/**
	 * Creates the random number generator for this prisoner: seeded from
	 * the {@code pd.seed} system property if present, otherwise
	 * non-deterministic.
	 *
	 * @return a seeded or unseeded {@link Random}
	 * @throws NumberFormatException
	 *             if {@code pd.seed} is not a parsable long
	 */
	private static Random createRandom() {
		String seed = System.getProperty("pd.seed");
		return seed != null ? new Random(Long.parseLong(seed)) : new Random();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns {@link Answer#Cooperate} or {@link Answer#Defect} with
	 * probability 1/2 each.
	 * </p>
	 */
	@Override
	public Answer choice() {
		return rnd.nextBoolean() ? Answer.Cooperate : Answer.Defect;
	}

}