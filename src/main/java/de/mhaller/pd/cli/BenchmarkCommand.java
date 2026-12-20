package de.mhaller.pd.cli;

import de.mhaller.pd.Benchmark;
import de.mhaller.pd.Strategies;

/**
 * The {@code benchmark} command: round-robin benchmark of all enabled
 * strategies.
 *
 * <p>
 * Options:
 * </p>
 * <ul>
 * <li>{@code --rounds <n>} — rounds per matchup, default 1000</li>
 * <li>{@code --seed <long>} — seed for the probabilistic strategies,
 * default 42</li>
 * <li>{@code --help} — command help</li>
 * </ul>
 *
 * @author Mike Haller
 */
final class BenchmarkCommand {

	/** Default seed, making the benchmark reproducible. */
	static final long DEFAULT_SEED = 42L;

	/**
	 * Runs the benchmark.
	 *
	 * @param args
	 *            the command arguments (without the command name)
	 * @param verbose
	 *            global verbose flag
	 */
	void run(String[] args, boolean verbose) {
		OptionParser options = new OptionParser()
				.parse(args, new String[] { "rounds", "seed" }, new String[] { "help" });
		if (options.flag("help")) {
			System.out.print(usage());
			return;
		}

		int rounds = options.intValue("rounds", Benchmark.DEFAULT_ROUNDS);
		long seed = options.longValue("seed", DEFAULT_SEED);
		if (rounds <= 0)
			throw new IllegalArgumentException("--rounds must be positive: " + rounds);

		System.setProperty("pd.seed", Long.toString(seed));
		System.out.printf("benchmark: %d strategies, %d rounds per matchup, seed %d%n",
				Strategies.benchmarkSet().size(), rounds, seed);
		Benchmark.run(Strategies.benchmarkSet(), rounds, verbose);
	}

	/**
	 * @return the usage text of the benchmark command
	 */
	private static String usage() {
		StringBuilder usage = new StringBuilder();
		usage.append("Usage: ").append(Cli.NAME)
				.append(" benchmark [options]\n");
		usage.append("\n");
		usage.append("Options:\n");
		usage.append("  --rounds <n>   rounds per matchup (default ")
				.append(Benchmark.DEFAULT_ROUNDS).append(")\n");
		usage.append("  --seed <long>  seed for the probabilistic strategies (default ")
				.append(DEFAULT_SEED).append(")\n");
		usage.append("  --help         show this help and exit\n");
		return usage.toString();
	}

}
