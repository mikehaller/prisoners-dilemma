package de.mhaller.pd.cli;

import java.util.List;

import de.mhaller.pd.Answer;
import de.mhaller.pd.Game;
import de.mhaller.pd.Pair;
import de.mhaller.pd.Prisoner;
import de.mhaller.pd.Round;
import de.mhaller.pd.Strategies;

/**
 * The {@code simulate} command: a head-to-head duel of two named
 * strategies over a fixed number of rounds.
 *
 * <p>
 * Options:
 * </p>
 * <ul>
 * <li>{@code --rounds <n>} — rounds of the duel, default 100</li>
 * <li>{@code --seed <long>} — seed for the probabilistic strategies,
 * default 42</li>
 * <li>{@code --help} — command help</li>
 * </ul>
 *
 * <p>
 * The duel is played without noise; with {@code -v/--verbose} every
 * round is printed with the answers each prisoner played and the months
 * served. The prisoner with the lower total of months wins the duel.
 * </p>
 *
 * @author Mike Haller
 */
final class SimulateCommand {

	/** Default seed, making the duel reproducible. */
	static final long DEFAULT_SEED = 42L;

	/** Default number of rounds of the duel. */
	static final int DEFAULT_ROUNDS = 100;

	/**
	 * Runs the duel.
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

		List<String> positionals = options.positionals();
		if (positionals.size() != 2)
			throw new IllegalArgumentException(
					"simulate expects exactly two strategy names, got "
							+ positionals.size());
		int rounds = options.intValue("rounds", DEFAULT_ROUNDS);
		long seed = options.longValue("seed", DEFAULT_SEED);
		if (rounds <= 0)
			throw new IllegalArgumentException("--rounds must be positive: " + rounds);

		System.setProperty("pd.seed", Long.toString(seed));
		Prisoner first = instantiate(Strategies.byName(positionals.get(0)));
		Prisoner second = instantiate(Strategies.byName(positionals.get(1)));
		String firstName = first.getClass().getSimpleName();
		String secondName = second.getClass().getSimpleName();

		Game game = new Game(new Pair<Prisoner>(first, second));
		int monthsFirst = 0;
		int monthsSecond = 0;
		for (int i = 0; i < rounds; i++) {
			Round round = game.deal();
			int m1 = round.getSentence(first).months();
			int m2 = round.getSentence(second).months();
			monthsFirst += m1;
			monthsSecond += m2;
			if (verbose) {
				Answer firstAnswer = answerOf(m1, m2);
				Answer secondAnswer = answerOf(m2, m1);
				System.out.printf("round %3d: %s %s, %s %s | months: %s %d, %s %d%n",
						i + 1, firstName, firstAnswer, secondName, secondAnswer,
						firstName, m1, secondName, m2);
			}
		}

		System.out.printf("%s: %d months (%.1f avg over %d rounds)%n",
				firstName, monthsFirst, monthsFirst / (double) rounds, rounds);
		System.out.printf("%s: %d months (%.1f avg over %d rounds)%n",
				secondName, monthsSecond, monthsSecond / (double) rounds, rounds);
		if (monthsFirst < monthsSecond)
			System.out.println("winner: " + firstName);
		else if (monthsSecond < monthsFirst)
			System.out.println("winner: " + secondName);
		else
			System.out.println("winner: tie");
	}

	/**
	 * Decodes the answer a prisoner played from the pair of months of the
	 * round: each of the four possible sentence pairs ({@code 1/1},
	 * {@code 3/3}, {@code 0/12} and {@code 12/0}) identifies the move
	 * combination uniquely.
	 *
	 * @param ownMonths
	 *            the months served by the prisoner in question
	 * @param otherMonths
	 *            the months served by the opponent (unused except for
	 *            documentation)
	 * @return the answer the prisoner played
	 * @throws IllegalStateException
	 *             if the months do not form a known sentence pair
	 */
	private static Answer answerOf(int ownMonths, int otherMonths) {
		if (ownMonths == Game.FREE.months())
			return Answer.Defect;
		if (ownMonths == Game.THREE_MONTH_SENTENCE.months())
			return Answer.Defect;
		if (ownMonths == Game.MINOR_CHARGE.months())
			return Answer.Cooperate;
		if (ownMonths == Game.FULL_CHARGE.months())
			return Answer.Cooperate;
		throw new IllegalStateException(
				"unexpected sentence pair: " + ownMonths + "/" + otherMonths);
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
	 * @return the usage text of the simulate command
	 */
	private static String usage() {
		StringBuilder usage = new StringBuilder();
		usage.append("Usage: ").append(Cli.NAME)
				.append(" simulate <strategy-a> <strategy-b> [options]\n");
		usage.append("\n");
		usage.append("Options:\n");
		usage.append("  --rounds <n>   rounds of the duel (default ")
				.append(DEFAULT_ROUNDS).append(")\n");
		usage.append("  --seed <long>  seed for the probabilistic strategies (default ")
				.append(DEFAULT_SEED).append(")\n");
		usage.append("  --help         show this help and exit\n");
		return usage.toString();
	}

}
