package de.mhaller.pd;

import java.util.Random;

public class RandomPrisoner extends AbstractPrisoner{

	/**
	 * Set the system property "pd.seed" to make this strategy deterministic,
	 * e.g. -Dpd.seed=42. Without it, behavior is non-deterministic.
	 */
	private final Random rnd = createRandom();

	private static Random createRandom() {
		String seed = System.getProperty("pd.seed");
		return seed != null ? new Random(Long.parseLong(seed)) : new Random();
	}
	
	@Override
	public Answer choice() {
		return rnd.nextBoolean() ? Answer.Cooperate : Answer.Defect;
	}

}
