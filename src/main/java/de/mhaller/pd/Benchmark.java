package de.mhaller.pd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Round-robin benchmark of the {@link Prisoner} strategies.
 *
 * <p>
 * Every strategy is played against every other strategy (including
 * itself) for a fixed number of rounds, and the total months of jail
 * time served by the first prisoner is accumulated per matchup. The
 * results are printed sorted by that total (ascending), one line per
 * matchup in the form {@code StrategyA vs StrategyB&nbsp;&nbsp;=&gt;
 * months}.
 * </p>
 *
 * <p>
 * The probabilistic strategies are deterministic when the {@code pd.seed}
 * system property is set (see {@link Seeds}); the command line interface
 * ({@code de.mhaller.pd.cli.Cli benchmark}) sets it from its {@code
 * --seed} option. See {@code docs/BENCHMARK.md} for documented results.
 * </p>
 *
 * @author Mike Haller
 */
public final class Benchmark {

	/** Default number of rounds played in each matchup. */
	public static final int DEFAULT_ROUNDS = 1000;

	private Benchmark() {
		// utility class
	}

	/**
	 * Plays every ordered strategy pair for the given number of rounds and
	 * prints the accumulated months of the first prisoner per matchup,
	 * sorted ascending.
	 *
	 * @param strategies
	 *            the strategies to play, in registration order
	 * @param rounds
	 *            the number of rounds played in each matchup
	 * @param verbose
	 *            if {@code true}, prints a progress line every 100 played
	 *            matchups
	 */
	public static void run(List<Class<? extends Prisoner>> strategies, int rounds,
			boolean verbose) {
		Map<String, AtomicInteger> sentences = new HashMap<String, AtomicInteger>();
		int total = strategies.size() * strategies.size();
		int played = 0;

		for (Class<? extends Prisoner> first : strategies) {
			for (Class<? extends Prisoner> second : strategies) {
				Prisoner p1 = instantiate(first);
				Prisoner p2 = instantiate(second);
				Game game = new Game(new Pair<Prisoner>(p1, p2));
				String key = first.getSimpleName() + " vs " + second.getSimpleName();
				for (int i = 0; i < rounds; i++) {
					Round round = game.deal();
					record(sentences, key, round.getSentence(p1).months());
				}
				played++;
				if (verbose && played % 100 == 0)
					System.out.printf("... %d of %d matchups played%n", played, total);
			}
		}

		List<Entry<String, AtomicInteger>> results = new ArrayList<Entry<String, AtomicInteger>>(
				sentences.entrySet());
		Collections.sort(results, new IntComp());
		for (Entry<String, AtomicInteger> entry : results)
			System.out.printf("%s\t\t=> %s%n", entry.getKey(), entry.getValue());
	}

	/**
	 * Creates a fresh instance of the given strategy via its no-arg
	 * constructor.
	 *
	 * @param clazz
	 *            the strategy class
	 * @return a new prisoner instance
	 */
	private static Prisoner instantiate(Class<? extends Prisoner> clazz) {
		try {
			return clazz.getDeclaredConstructor().newInstance();
		} catch (ReflectiveOperationException e) {
			throw new IllegalStateException("Cannot instantiate strategy "
					+ clazz.getName(), e);
		}
	}

	/**
	 * Accumulates the given months into the total recorded for the given
	 * matchup key, creating the total on first occurrence.
	 *
	 * @param sentences
	 *            the accumulated totals per matchup
	 * @param key
	 *            the matchup, e.g. {@code "TitForTatPrisoner vs PavlovPrisoner"}
	 * @param addValue
	 *            the months served in the current round
	 */
	private static void record(Map<String, AtomicInteger> sentences, String key,
			int addValue) {
		sentences.computeIfAbsent(key, k -> new AtomicInteger()).addAndGet(addValue);
	}

}
