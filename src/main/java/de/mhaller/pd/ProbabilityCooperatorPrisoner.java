package de.mhaller.pd;

import java.util.Random;

/**
 * A probability-p cooperator (SEP: "Cp"): it cooperates with a fixed
 * probability {@code p} in every round, independently of the opponent.
 *
 * <p>
 * {@link RandomPrisoner} is the special case {@code p = 0.5}. Values of p
 * near one approach {@link AlwaysCooperatePrisoner}, values near zero
 * approach {@link AlwaysDefectPrisoner}; the strategy is useful as a dial
 * between the two. It is not part of the benchmark's no-arg strategy list
 * because its default (p = 0.5) would merely duplicate RandomPrisoner.
 * </p>
 *
 * <p>
 * Non-deterministic by default; set the {@code pd.seed} system property
 * (see {@link Seeds}) for reproducible behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public class ProbabilityCooperatorPrisoner extends AbstractPrisoner {

	private final double probability;

	private final Random rnd = Seeds.create();

	/**
	 * Creates a cooperator with probability 0.5, i.e. behaviourally equal
	 * to {@link RandomPrisoner}.
	 */
	public ProbabilityCooperatorPrisoner() {
		this(0.5);
	}

	/**
	 * @param probability
	 *            the probability of cooperating in each round, in
	 *            [0, 1]
	 * @throws IllegalArgumentException
	 *             if the probability is outside [0, 1]
	 */
	public ProbabilityCooperatorPrisoner(double probability) {
		if (probability < 0 || probability > 1)
			throw new IllegalArgumentException(
					"probability must be in [0, 1]: " + probability);
		this.probability = probability;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns {@link Answer#Cooperate} with probability
	 * {@code probability}, {@link Answer#Defect} otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		return rnd.nextDouble() < probability ? Answer.Cooperate
				: Answer.Defect;
	}

}
