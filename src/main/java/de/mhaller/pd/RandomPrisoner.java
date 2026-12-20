package de.mhaller.pd;

import java.util.Random;

/**
 * A prisoner that cooperates and defects with equal probability,
 * independently in every round. Known as RAND in the strategy catalogs
 * of the literature; equivalently the ProbabilityCooperator with p = 0.5.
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

	private final Random rnd = Seeds.create();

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
