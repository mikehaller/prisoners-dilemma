package de.mhaller.pd;

import java.util.Random;

/**
 * The Joss strategy (JOSS): tit-for-tat with a sting. Equivalent to
 * the Naive Prober (NP) of the strategy catalogs of the literature.
 *
 * <p>
 * Like {@link TitForTatPrisoner} it retaliates against defection, but with
 * probability {@link #DEFECTION_PROBABILITY} it defects even after the
 * opponent cooperated. The occasional unprovoked defection makes Joss
 * players harder to exploit by strictly alternating opponents.
 * </p>
 *
 * <p>
 * Non-deterministic by default; set the {@code pd.seed} system property
 * (see {@link Seeds}) for reproducible behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public class JossPrisoner extends AbstractPrisoner {

	/** Probability of defecting even though the opponent cooperated. */
	public static final double DEFECTION_PROBABILITY = 0.1;

	private final Random rnd = Seeds.create();

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the first round; otherwise mirrors the opponent, except
	 * that it defects with probability {@link #DEFECTION_PROBABILITY} after
	 * the opponent's cooperation.
	 * </p>
	 */
	@Override
	public Answer choice() {
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.None)
			return Answer.Cooperate;
		if (last == Answer.Defect)
			return Answer.Defect;
		return rnd.nextDouble() < DEFECTION_PROBABILITY ? Answer.Defect
				: Answer.Cooperate;
	}

}
