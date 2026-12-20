package de.mhaller.pd.cli;

import de.mhaller.pd.tournament.Groups;
import de.mhaller.pd.tournament.Tournament;
import de.mhaller.pd.tournament.TournamentConfig;

/**
 * The {@code tournament} command: group-based Prisoner's Dilemma
 * tournament as specified in {@code docs/tournament.md}.
 *
 * <p>
 * Options:
 * </p>
 * <ul>
 * <li>{@code --preset <demo|kinship>} — group lineup, default demo</li>
 * <li>{@code --iterations <n>} — base iterations per game, default 200</li>
 * <li>{@code --noise <p>} — noise probability in [0, 1], default 0</li>
 * <li>{@code --seed <long>} — seed, default 42</li>
 * <li>{@code --endgame} — unknown endgame modifier (rule 9.1)</li>
 * <li>{@code --elimination} — evolutionary elimination (rule 7.1)</li>
 * <li>{@code --exclusion} — same-strategy exclusion (rule 2.1)</li>
 * <li>{@code --help} — command help</li>
 * </ul>
 *
 * @author Mike Haller
 */
final class TournamentCommand {

	/** Default seed, making the tournament reproducible. */
	static final long DEFAULT_SEED = 42L;

	/**
	 * Runs the tournament.
	 *
	 * @param args
	 *            the command arguments (without the command name)
	 * @param verbose
	 *            global verbose flag
	 */
	void run(String[] args, boolean verbose) {
		OptionParser options = new OptionParser().parse(args,
				new String[] { "preset", "iterations", "noise", "seed" },
				new String[] { "endgame", "elimination", "exclusion", "help" });
		if (options.flag("help")) {
			System.out.print(usage());
			return;
		}

		String preset = options.value("preset");
		if (preset == null)
			preset = Groups.DEMO;
		int iterations = options.intValue("iterations", TournamentConfig.DEFAULT_ITERATIONS);
		double noise = options.doubleValue("noise", 0.0);
		long seed = options.longValue("seed", DEFAULT_SEED);
		if (iterations <= 0)
			throw new IllegalArgumentException("--iterations must be positive: "
					+ iterations);

		System.setProperty("pd.seed", Long.toString(seed));
		TournamentConfig config = new TournamentConfig()
				.baseIterations(iterations)
				.noise(noise)
				.unknownEndgame(options.flag("endgame"))
				.evolutionaryElimination(options.flag("elimination"))
				.sameStrategyExclusion(options.flag("exclusion"));

		System.out.printf("tournament: preset %s, %d iterations, noise %.2f, seed %d%n",
				preset, iterations, noise, seed);
		if (verbose)
			System.out.printf("modifiers: endgame=%b elimination=%b exclusion=%b%n",
					options.flag("endgame"), options.flag("elimination"),
					options.flag("exclusion"));

		Tournament tournament = new Tournament(config);
		Groups.register(tournament, preset);
		tournament.run();
	}

	/**
	 * @return the usage text of the tournament command
	 */
	private static String usage() {
		StringBuilder usage = new StringBuilder();
		usage.append("Usage: ").append(Cli.NAME)
				.append(" tournament [options]\n");
		usage.append("\n");
		usage.append("Options:\n");
		usage.append("  --preset <demo|kinship>  group lineup (default ")
				.append(Groups.DEMO).append(")\n");
		usage.append("  --iterations <n>  base iterations per game (default ")
				.append(TournamentConfig.DEFAULT_ITERATIONS).append(")\n");
		usage.append("  --noise <p>       noise probability in [0, 1] (default 0)\n");
		usage.append("  --seed <long>     seed (default ").append(DEFAULT_SEED)
				.append(")\n");
		usage.append("  --endgame         unknown endgame modifier (rule 9.1)\n");
		usage.append("  --elimination     evolutionary elimination (rule 7.1)\n");
		usage.append("  --exclusion       same-strategy exclusion (rule 2.1)\n");
		usage.append("  --help            show this help and exit\n");
		return usage.toString();
	}

}
