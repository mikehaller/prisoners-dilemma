package de.mhaller.pd.cli;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Command line interface of the Prisoner's Dilemma simulation.
 *
 * <p>
 * The application prints its name and version at startup and then
 * dispatches one of three commands:
 * </p>
 * <ul>
 * <li>{@code benchmark} — round-robin benchmark of all strategies (see
 * {@link de.mhaller.pd.Benchmark}),</li>
 * <li>{@code tournament} — group-based tournament (see
 * {@link de.mhaller.pd.tournament.Tournament} and
 * {@code docs/tournament.md}),</li>
 * <li>{@code simulate} — head-to-head duel of two strategies.</li>
 * </ul>
 *
 * <p>
 * Global options ({@code -h}/{@code --help}, {@code -v}/{@code --verbose},
 * {@code --version}) are accepted <em>before</em> the command; each
 * command documents its own options and accepts {@code --help} itself.
 * All commands are reproducible: the default seed is 42 and can be
 * changed with {@code --seed}.
 * </p>
 *
 * <p>
 * The jar produced by {@code mvn package} is executable:
 * </p>
 *
 * <pre>
 * java -jar target/prisoners-dilemma-0.2.0.jar benchmark --rounds 500
 * </pre>
 *
 * @author Mike Haller
 */
public final class Cli {

	/** The application name, printed at startup. */
	public static final String NAME = "prisoners-dilemma";

	/** Version used when neither the manifest nor the build resource carries one. */
	private static final String FALLBACK_VERSION = "dev";

	/** Exit code for usage errors. */
	private static final int EXIT_USAGE = 1;

	/** Exit code for runtime failures. */
	private static final int EXIT_FAILURE = 2;

	private Cli() {
		// main class
	}

	/**
	 * @return the application version: the implementation version from the
	 *         jar manifest, else the filtered build resource
	 *         {@code /pd-version.properties}, else {@link #FALLBACK_VERSION}
	 */
	public static String version() {
		String version = Cli.class.getPackage().getImplementationVersion();
		if (version == null || version.isEmpty())
			version = buildResourceVersion();
		return version != null ? version : FALLBACK_VERSION;
	}

	/**
	 * @return the version from the filtered build resource, or
	 *         {@code null} when the resource is absent or unreadable
	 */
	private static String buildResourceVersion() {
		try (InputStream in = Cli.class
				.getResourceAsStream("/pd-version.properties")) {
			if (in == null)
				return null;
			Properties properties = new Properties();
			properties.load(in);
			String version = properties.getProperty("version");
			return version == null || version.isEmpty() ? null : version;
		} catch (IOException e) {
			return null;
		}
	}

	/**
	 * Entry point: prints the name and version, then runs the requested
	 * command.
	 *
	 * @param args
	 *            the command line arguments
	 */
	public static void main(String[] args) {
		System.out.println(NAME + " " + version());
		int exit;
		try {
			exit = dispatch(args);
		} catch (IllegalArgumentException e) {
			System.err.println("error: " + e.getMessage());
			System.err.println();
			System.err.println(usage());
			exit = EXIT_USAGE;
		} catch (RuntimeException e) {
			System.err.println("error: " + e);
			exit = EXIT_FAILURE;
		}
		System.exit(exit);
	}

	/**
	 * Extracts the global options (which must precede the command),
	 * determines the command and delegates to it.
	 *
	 * @param args
	 *            the full command line arguments
	 * @return the exit code
	 */
	private static int dispatch(String[] args) {
		boolean help = false;
		boolean version = false;
		boolean verbose = false;
		String command = null;
		List<String> rest = new ArrayList<String>();
		for (String arg : args) {
			if (command == null && arg.equals("-h"))
				help = true;
			else if (command == null && arg.equals("--help"))
				help = true;
			else if (command == null && arg.equals("--version"))
				version = true;
			else if (command == null && (arg.equals("-v") || arg.equals("--verbose")))
				verbose = true;
			else if (command == null)
				command = arg;
			else
				rest.add(arg);
		}

		if (version) {
			// the startup banner already is the name+version line
			return 0;
		}
		if (help || command == null) {
			System.out.print(usage());
			return help ? 0 : EXIT_USAGE;
		}

		switch (command) {
		case "benchmark":
			new BenchmarkCommand().run(rest.toArray(new String[0]), verbose);
			return 0;
		case "tournament":
			new TournamentCommand().run(rest.toArray(new String[0]), verbose);
			return 0;
		case "simulate":
			new SimulateCommand().run(rest.toArray(new String[0]), verbose);
			return 0;
		default:
			throw new IllegalArgumentException("unknown command: " + command);
		}
	}

	/**
	 * @return the global usage text, listing commands and global options
	 */
	public static String usage() {
		StringBuilder usage = new StringBuilder();
		usage.append("Usage: ").append(NAME).append(" [global options] <command> [command options]\n");
		usage.append("\n");
		usage.append("Commands:\n");
		usage.append("  benchmark            round-robin benchmark of all strategies\n");
		usage.append("  tournament           group-based tournament (docs/tournament.md)\n");
		usage.append("  simulate <a> <b>     head-to-head duel of two strategies\n");
		usage.append("\n");
		usage.append("Global options (before the command):\n");
		usage.append("  -h, --help           show this help and exit\n");
		usage.append("  -v, --verbose        verbose output\n");
		usage.append("      --version        print name and version and exit\n");
		usage.append("\n");
		usage.append("Run '<command> --help' for the options of a single command.\n");
		return usage.toString();
	}

}
