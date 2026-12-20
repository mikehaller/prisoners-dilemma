package de.mhaller.pd;

import java.util.Random;

/**
 * A generous tit-for-tat: like {@link TitForTatPrisoner}, but with
 * probability {@link #FORGIVENESS_PROBABILITY} it cooperates even after
 * being defected against.
 *
 * <p>
 * The forgiveness probability is not arbitrary: following the standard
 * construction (e.g. the Stanford Encyclopedia of Philosophy's strategy
 * table, GTFT = R(1,1,g)), it is derived from the game's payoffs
 * <code>g = min(1 - (T-R)/(R-S), (R-P)/(T-P))</code>, where R, P, T and S
 * are the reward, punishment, temptation and sucker payoffs. With this
 * game's months-based payoffs (reward 1, punishment 3, temptation 0,
 * sucker 12 months — i.e. negated as utilities), that yields
 * <code>g = 2/3</code>.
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

	/**
	 * Probability of cooperating even though the opponent defected, derived
	 * from the payoffs as
	 * <code>min(1 - (T-R)/(R-S), (R-P)/(T-P))</code>.
	 */
	public static final double FORGIVENESS_PROBABILITY = forgivenessProbability();

	private final Random rnd = Seeds.create();

	/**
	 * Computes the canonical generous-tit-for-tat forgiveness probability
	 * from this game's payoffs. Months are inverted into utilities
	 * (serving fewer months is better): reward R = -1, punishment
	 * P = -3, temptation T = 0, sucker S = -12.
	 *
	 * @return <code>min(1 - (T-R)/(R-S), (R-P)/(T-P))</code> for this game
	 *         (2/3)
	 */
	private static double forgivenessProbability() {
		double r = -Game.MINOR_CHARGE.months();
		double p = -Game.THREE_MONTH_SENTENCE.months();
		double t = -Game.FREE.months();
		double s = -Game.FULL_CHARGE.months();
		return Math.min(1 - (t - r) / (r - s), (r - p) / (t - p));
	}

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
