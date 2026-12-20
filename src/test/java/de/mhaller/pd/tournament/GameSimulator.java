package de.mhaller.pd.tournament;

import de.mhaller.pd.Answer;
import de.mhaller.pd.Prisoner;

/**
 * Plays a single pairwise game (rule 3.3) between two registered
 * strategies.
 *
 * <p>
 * Each game instantiates fresh prisoners, so no state leaks between
 * games. In every iteration both prisoners choose simultaneously; under
 * the Noise modifier (rule 9.3) each intended move is passed through
 * {@link TournamentConfig#effectiveMove(Answer)} and the <em>effective</em>
 * move is what both sides observe via
 * {@link Prisoner#tellOpponentsResult(Answer)} — this is what rule 5.2
 * requires of memory. The organizer (this class) counts intended vs.
 * effective moves for the noise log.
 * </p>
 *
 * <p>
 * Note on rule 5.1 (memory of own and opponent's moves): the
 * {@link Prisoner} interface reveals only the opponent's moves; own-move
 * memory is a strategy-internal concern (strategies such as
 * {@link de.mhaller.pd.AdaptivePrisoner} track it themselves), while the
 * tournament harness guarantees the opponent side and the noise
 * semantics.
 * </p>
 *
 * @author Mike Haller
 */
public class GameSimulator {

	/**
	 * The outcome of a single game.
	 */
	public static class GameResult {

		private final double scoreFirst;

		private final double scoreSecond;

		private final int iterations;

		GameResult(double scoreFirst, double scoreSecond, int iterations) {
			this.scoreFirst = scoreFirst;
			this.scoreSecond = scoreSecond;
			this.iterations = iterations;
		}

		/**
		 * @return the payoff-matrix total of the first prisoner (rule 4.3)
		 */
		public double getScoreFirst() {
			return scoreFirst;
		}

		/**
		 * @return the payoff-matrix total of the second prisoner
		 */
		public double getScoreSecond() {
			return scoreSecond;
		}

		/**
		 * @return the actual number of iterations played (hidden from the
		 *         prisoners under the Unknown Endgame modifier)
		 */
		public int getIterations() {
			return iterations;
		}

	}

	private final TournamentConfig config;

	private int noiseFlips;

	private int intendedMoves;

	/**
	 * @param config
	 *            the tournament configuration
	 */
	public GameSimulator(TournamentConfig config) {
		this.config = config;
	}

	/**
	 * Plays one game between fresh instances of the two strategy classes.
	 *
	 * @param first
	 *            the first prisoner's strategy
	 * @param second
	 *            the second prisoner's strategy
	 * @return the game result
	 */
	public GameResult play(Class<? extends Prisoner> first,
			Class<? extends Prisoner> second) {
		Prisoner p1 = instantiate(first);
		Prisoner p2 = instantiate(second);

		int iterations = config.nextGameLength();
		double score1 = 0;
		double score2 = 0;

		for (int i = 0; i < iterations; i++) {
			Answer intended1 = p1.choice();
			Answer intended2 = p2.choice();
			intendedMoves += 2;

			Answer effective1 = config.effectiveMove(intended1);
			Answer effective2 = config.effectiveMove(intended2);
			if (effective1 != intended1)
				noiseFlips++;
			if (effective2 != intended2)
				noiseFlips++;

			score1 += Payoffs.score(effective1, effective2);
			score2 += Payoffs.score(effective2, effective1);

			// rules 5.2, 9.3: memory (for both sides) records effective
			// moves
			p1.tellOpponentsResult(effective2);
			p2.tellOpponentsResult(effective1);
		}
		return new GameResult(score1, score2, iterations);
	}

	private static Prisoner instantiate(Class<? extends Prisoner> clazz) {
		try {
			return clazz.getDeclaredConstructor().newInstance();
		} catch (ReflectiveOperationException e) {
			throw new IllegalStateException(
					"strategy needs a no-arg constructor: " + clazz, e);
		}
	}

	/**
	 * @return the number of moves flipped by the Noise modifier so far
	 *         (organizer's noise log, rule 9.3)
	 */
	public int getNoiseFlips() {
		return noiseFlips;
	}

	/**
	 * @return the total number of intended moves played so far
	 */
	public int getIntendedMoves() {
		return intendedMoves;
	}

}
