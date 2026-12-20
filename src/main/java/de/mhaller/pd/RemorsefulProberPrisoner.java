package de.mhaller.pd;

import java.util.Random;

/**
 * Remorseful Prober (RP): like the Naive Prober (our
 * {@link JossPrisoner}), it occasionally defects with a small
 * probability while the opponent cooperates — but unlike Joss, it feels
 * remorse: when its probe is answered with a defection, it tries to
 * break the ensuing series of mutual defections by cooperating for
 * {@link #REMORSE_ROUNDS} rounds.
 *
 * <p>
 * Non-deterministic by default; set the {@code pd.seed} system property
 * (see {@link Seeds}) for reproducible behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public class RemorsefulProberPrisoner extends AbstractPrisoner {

	/** Probability of probing (defecting) while the opponent cooperates. */
	public static final double PROBE_PROBABILITY = 0.1;

	/** Cooperation rounds after a punished probe. */
	public static final int REMORSE_ROUNDS = 2;

	private final Random rnd = Seeds.create();

	private boolean probed;

	private int remorseLeft;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Mirrors the opponent's defection, probes the opponent's cooperation
	 * with probability {@link #PROBE_PROBABILITY}, and cooperates for
	 * {@link #REMORSE_ROUNDS} rounds after a probe that was punished.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (remorseLeft > 0) {
			remorseLeft--;
			return Answer.Cooperate;
		}
		Answer last = getLastOpponentsAnswer();
		if (last == Answer.Defect)
			return Answer.Defect;
		if (last == Answer.None)
			return Answer.Cooperate;
		if (rnd.nextDouble() < PROBE_PROBABILITY) {
			probed = true;
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * A defection of the opponent after our probe triggers remorse; any
	 * cooperation ends the probe state.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Cooperate)
			probed = false;
		else if (probed && lastOpponentsAnswer == Answer.Defect) {
			probed = false;
			remorseLeft = REMORSE_ROUNDS;
		}
	}

}
