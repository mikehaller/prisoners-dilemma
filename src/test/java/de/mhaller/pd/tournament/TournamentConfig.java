package de.mhaller.pd.tournament;

import java.util.Random;

import de.mhaller.pd.Answer;

/**
 * Configuration of a {@link Tournament}: length, modifiers and the
 * random source used by them.
 *
 * <p>
 * The random source honours the {@code pd.seed} system property (same
 * convention as the strategies): set it for reproducible tournaments.
 * </p>
 *
 * @author Mike Haller
 */
public class TournamentConfig {

	/** Standard game length in iterations (rule 4.1). */
	public static final int DEFAULT_ITERATIONS = 200;

	/** Maximum deviation of the Unknown Endgame modifier, in iterations. */
	public static final int ENDGAME_JITTER = 3;

	private int baseIterations = DEFAULT_ITERATIONS;

	private boolean unknownEndgame;

	private double noiseProbability;

	private boolean evolutionaryElimination;

	private boolean sameStrategyExclusion;

	private final Random rnd = createRandom();

	/**
	 * @return the random source; seeded from the {@code pd.seed} system
	 *         property if set, unseeded otherwise
	 */
	private static Random createRandom() {
		String seed = System.getProperty("pd.seed");
		return seed != null ? new Random(Long.parseLong(seed))
				: new Random();
	}

	/**
	 * @return the number of iterations of a standard game (rule 4.1)
	 */
	public int getBaseIterations() {
		return baseIterations;
	}

	/**
	 * Sets the standard game length.
	 *
	 * @param baseIterations
	 *            number of iterations, at least 1
	 * @return this configuration, for chaining
	 */
	public TournamentConfig baseIterations(int baseIterations) {
		if (baseIterations < 1)
			throw new IllegalArgumentException(
					"baseIterations must be >= 1: " + baseIterations);
		this.baseIterations = baseIterations;
		return this;
	}

	/**
	 * @return {@code true} if the Unknown Endgame modifier (rule 9.1) is
	 *         active
	 */
	public boolean isUnknownEndgame() {
		return unknownEndgame;
	}

	/**
	 * Enables or disables the Unknown Endgame modifier: the actual game
	 * length varies within &plusmn;{@link #ENDGAME_JITTER} iterations
	 * around the baseline and is hidden from the prisoners.
	 *
	 * @param unknownEndgame
	 *            whether the modifier is active
	 * @return this configuration, for chaining
	 */
	public TournamentConfig unknownEndgame(boolean unknownEndgame) {
		this.unknownEndgame = unknownEndgame;
		return this;
	}

	/**
	 * @return the probability (rule 9.3) with which each intended move is
	 *         flipped by synthetic execution error
	 */
	public double getNoiseProbability() {
		return noiseProbability;
	}

	/**
	 * Sets the Noise modifier (rule 9.3).
	 *
	 * @param noiseProbability
	 *            flip probability in [0, 1]; 0 disables the modifier
	 * @return this configuration, for chaining
	 * @throws IllegalArgumentException
	 *             if the probability is outside [0, 1]
	 */
	public TournamentConfig noise(double noiseProbability) {
		if (noiseProbability < 0 || noiseProbability > 1)
			throw new IllegalArgumentException(
					"noiseProbability must be in [0, 1]: "
							+ noiseProbability);
		this.noiseProbability = noiseProbability;
		return this;
	}

	/**
	 * @return {@code true} if the Evolutionary Elimination modifier
	 *         (rules 7.1, 9.2) is active
	 */
	public boolean isEvolutionaryElimination() {
		return evolutionaryElimination;
	}

	/**
	 * Enables or disables the Evolutionary Elimination modifier.
	 *
	 * @param evolutionaryElimination
	 *            whether the modifier is active
	 * @return this configuration, for chaining
	 */
	public TournamentConfig evolutionaryElimination(
			boolean evolutionaryElimination) {
		this.evolutionaryElimination = evolutionaryElimination;
		return this;
	}

	/**
	 * @return {@code true} if the Same-Strategy Exclusion variant
	 *         (rule 3.2) is active
	 */
	public boolean isSameStrategyExclusion() {
		return sameStrategyExclusion;
	}

	/**
	 * Enables or disables the Same-Strategy Exclusion variant (rule 3.2):
	 * prisoners do not play against opponents using the same strategy.
	 *
	 * @param sameStrategyExclusion
	 *            whether the variant is active
	 * @return this configuration, for chaining
	 */
	public TournamentConfig sameStrategyExclusion(boolean sameStrategyExclusion) {
		this.sameStrategyExclusion = sameStrategyExclusion;
		return this;
	}

	/**
	 * Returns the number of iterations of the next game, applying the
	 * Unknown Endgame modifier (rule 4.1) if active.
	 *
	 * @return the game length in iterations
	 */
	public int nextGameLength() {
		if (!unknownEndgame)
			return baseIterations;
		return baseIterations + rnd.nextInt(2 * ENDGAME_JITTER + 1)
				- ENDGAME_JITTER;
	}

	/**
	 * Applies the Noise modifier (rules 5.2, 9.3) to an intended move.
	 *
	 * @param intended
	 *            the move the prisoner intended to play
	 * @return the effective move; equal to {@code intended} unless the
	 *         random source decides to flip it
	 */
	public Answer effectiveMove(Answer intended) {
		if (noiseProbability > 0
				&& rnd.nextDouble() < noiseProbability)
			return intended == Answer.Cooperate ? Answer.Defect
					: Answer.Cooperate;
		return intended;
	}

}
