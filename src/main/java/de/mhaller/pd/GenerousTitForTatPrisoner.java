package de.mhaller.pd;

import java.util.Random;

/**
 * A generous tit-for-tat: like {@link TitForTatPrisoner}, but with
 * probability {@link #FORGIVENESS_PROBABILITY} it cooperates even after
 * being defected against.
 *
 * <p>
 * The occasional unearned cooperation breaks cycles of mutual
 * retaliation: an opponent that alternates exploitation and apology is
 * lured back into cooperation sooner.
 * </p>
 *
 * <p>
 * Non-deterministic by default; set the {@code pd.seed} system property
 * (see {@link Seeds}) for reproducible behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public class GenerousTitForTatPrisoner extends AbstractPrisoner {

	/** Probability of cooperating even though the opponent defected. */
	public static final double FORGIVENESS_PROBABILITY = 0.1;

	private final Random rnd = Seeds.create();

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the first round and after the opponent's cooperation;
	 * after the opponent's defection it cooperates with probability
	 * {@link #FORGIVENESS_PROBABILITY} and defects otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.None)
			return Answer.Cooperate;
		if (last == Answer.Cooperate)
			return Answer.Cooperate;
		return rnd.nextDouble() < FORGIVENESS_PROBABILITY ? Answer.Cooperate
				: Answer.Defect;
	}

}