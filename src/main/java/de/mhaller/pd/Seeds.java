package de.mhaller.pd;

import java.util.Random;

/**
 * Factory for the random number generators of the probabilistic strategies.
 *
 * <p>
 * All generators are seeded from the {@code pd.seed} system property when
 * it is set (e.g. {@code -Dpd.seed=42}), making the strategies — and the
 * benchmark — deterministic. Without the property they are
 * non-deterministic.
 * </p>
 *
 * @author Mike Haller
 */
final class Seeds {

	private Seeds() {
		// utility class
	}

	/**
	 * Creates a random number generator: seeded from the {@code pd.seed}
	 * system property if present, otherwise non-deterministic.
	 *
	 * @return a seeded or unseeded {@link Random}
	 * @throws NumberFormatException
	 *             if {@code pd.seed} is not a parsable long
	 */
	static Random create() {
		String seed = System.getProperty("pd.seed");
		return seed != null ? new Random(Long.parseLong(seed)) : new Random();
	}

}
