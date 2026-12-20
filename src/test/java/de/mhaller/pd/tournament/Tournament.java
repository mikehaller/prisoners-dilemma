package de.mhaller.pd.tournament;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.mhaller.pd.Prisoner;
import de.mhaller.pd.tournament.Group.Member;

/**
 * A group-based Prisoner's Dilemma tournament as specified in
 * {@code docs/tournament.md}.
 *
 * <p>
 * Overview of the flow (rule references in parentheses):
 * </p>
 * <ul>
 * <li>Groups of 2 to 5 prisoners are registered with fixed strategies
 * (rules 1.1 - 1.4).</li>
 * <li>The tournament runs <em>y = groups - 1</em> rounds (rule 2.1); in
 * each round every eligible cross-group pairing plays one game
 * (rules 2.2, 3.1 - 3.3).</li>
 * <li>Each game lasts about 200 iterations and is scored with the
 * payoff matrix (rules 4.1 - 4.3); noise and unknown endgame are
 * applied by the {@link GameSimulator}.</li>
 * <li>Under the Evolutionary Elimination modifier the lowest-scoring
 * group is eliminated after each round (rules 7.1 - 7.3); ties go to
 * sudden death (rule 8.1).</li>
 * <li>Finally, individual prisoners are ranked by their average score
 * per game and the top three are recognized alongside the winning
 * group (rules 6.1 - 6.3).</li>
 * </ul>
 *
 * <p>
 * Set the {@code pd.seed} system property for reproducible tournaments.
 * </p>
 *
 * @author Mike Haller
 */
public class Tournament {

	/** Safety guard against endless sudden-death loops. */
	private static final int SUDDEN_DEATH_GUARD = 20;

	private final TournamentConfig config;

	private final GameSimulator simulator;

	private final List<Group> groups = new ArrayList<Group>();

	private int round;

	/**
	 * @param config
	 *            the tournament configuration
	 */
	public Tournament(TournamentConfig config) {
		this.config = config;
		this.simulator = new GameSimulator(config);
	}

	/**
	 * Registers a group for the tournament (rules 1.1 - 1.3).
	 *
	 * @param name
	 *            the group's display name
	 * @param strategies
	 *            the strategies of the group's prisoners; 2 to 5,
	 *            duplicates allowed (rule 1.4)
	 * @return the registered group
	 * @throws IllegalArgumentException
	 *             if the group size is invalid or the tournament already
	 *             started
	 */
	public Group register(String name,
			Class<? extends Prisoner>... strategies) {
		if (!groups.isEmpty() && round > 0)
			throw new IllegalStateException(
					"the tournament has already started");
		Group group = new Group(name, strategies);
		groups.add(group);
		return group;
	}

	/**
	 * @return the registered groups, in registration order
	 */
	public List<Group> getGroups() {
		return java.util.Collections.unmodifiableList(groups);
	}

	/**
	 * Runs the whole tournament (rules 2.1, 7) and prints the round
	 * summaries, the individual podium and the winner.
	 */
	public void run() {
		int rounds = groups.size() - 1;
		System.out.println("Tournament with " + groups.size()
				+ " groups, " + rounds + " rounds, "
				+ describe(config) + ".");

		for (round = 1; round <= rounds; round++) {
			List<Group> active = activeGroups();
			System.out.println();
			System.out.println("Round " + round + " (" + active.size()
					+ " active groups)");

			for (Group group : groups)
				group.resetRound();

			int games = playRound(active);
			System.out.println("  " + games + " games played.");
			for (Group group : active)
				System.out.printf("  %-12s round score %8.1f%n", group
						.getName(), group.getRoundScore());

			if (config.isEvolutionaryElimination() && active.size() > 1) {
				Group eliminated = eliminateLowest(active);
				System.out.println("  eliminated: " + eliminated.getName());
			}
		}

		printResults();
	}

	private static String describe(TournamentConfig config) {
		StringBuilder sb = new StringBuilder();
		sb.append(config.getBaseIterations()).append(" iterations");
		if (config.isUnknownEndgame())
			sb.append(", unknown endgame");
		if (config.getNoiseProbability() > 0)
			sb.append(", noise ").append(config.getNoiseProbability());
		if (config.isEvolutionaryElimination())
			sb.append(", evolutionary elimination");
		if (config.isSameStrategyExclusion())
			sb.append(", same-strategy exclusion");
		return sb.toString();
	}

	private int playRound(List<Group> active) {
		int games = 0;
		for (int i = 0; i < active.size(); i++) {
			for (int j = i + 1; j < active.size(); j++) {
				Group g1 = active.get(i);
				Group g2 = active.get(j);
				for (Member m1 : g1.getMembers())
					for (Member m2 : g2.getMembers()) {
						if (config.isSameStrategyExclusion()
								&& m1.getStrategy() == m2.getStrategy())
							continue; // rule 3.2
						GameSimulator.GameResult result = simulator.play(
								m1.getStrategy(), m2.getStrategy());
						m1.record(result.getScoreFirst());
						m2.record(result.getScoreSecond());
						games++;
					}
			}
		}
		return games;
	}

	private List<Group> activeGroups() {
		List<Group> active = new ArrayList<Group>();
		for (Group group : groups)
			if (group.isActive())
				active.add(group);
		return active;
	}

	private Group eliminateLowest(List<Group> active) {
		List<Group> tied = tiedLowest(active);
		int guard = 0;
		while (tied.size() > 1 && guard++ < SUDDEN_DEATH_GUARD) {
			System.out.println("  tie at the bottom (" + tied + ")"
					+ ": sudden death");
			tied = suddenDeath(tied);
		}
		if (tied.size() > 1)
			System.out.println("  WARNING: sudden death did not separate "
					+ tied + "; eliminating " + tied.get(0));
		Group eliminated = tied.get(0);
		eliminated.deactivate(); // rule 7.2
		return eliminated;
	}

	private List<Group> tiedLowest(List<Group> groupsList) {
		double lowest = Double.MAX_VALUE;
		for (Group group : groupsList)
			lowest = Math.min(lowest, group.getRoundScore());
		List<Group> tied = new ArrayList<Group>();
		for (Group group : groupsList)
			if (group.getRoundScore() == lowest)
				tied.add(group);
		return tied;
	}

	/**
	 * Sudden death (rule 8.1) among tied groups: all cross-group member
	 * pairings play an additional game; the groups are re-ranked by their
	 * sudden-death average.
	 */
	private List<Group> suddenDeath(List<Group> tied) {
		Map<Group, double[]> suddenDeath = new HashMap<Group, double[]>();
		for (Group group : tied)
			suddenDeath.put(group, new double[2]); // [points, games]

		for (int i = 0; i < tied.size(); i++) {
			for (int j = i + 1; j < tied.size(); j++) {
				Group g1 = tied.get(i);
				Group g2 = tied.get(j);
				for (Member m1 : g1.getMembers())
					for (Member m2 : g2.getMembers()) {
						GameSimulator.GameResult result = simulator.play(
								m1.getStrategy(), m2.getStrategy());
						double[] s1 = suddenDeath.get(g1);
						double[] s2 = suddenDeath.get(g2);
						s1[0] += result.getScoreFirst();
						s1[1]++;
						s2[0] += result.getScoreSecond();
						s2[1]++;
					}
			}
		}

		double lowest = Double.MAX_VALUE;
		for (Group group : tied) {
			double[] s = suddenDeath.get(group);
			lowest = Math.min(lowest, s[1] > 0 ? s[0] / s[1] : 0);
		}
		List<Group> next = new ArrayList<Group>();
		for (Group group : tied) {
			double[] s = suddenDeath.get(group);
			if ((s[1] > 0 ? s[0] / s[1] : 0) == lowest)
				next.add(group);
		}
		return next;
	}

	private void printResults() {
		System.out.println();
		System.out.println("Final group standings (rule 6.2):");
		List<Group> ranked = new ArrayList<Group>(groups);
		ranked.sort((g1, g2) -> Double.compare(g2.getScore(),
				g1.getScore()));
		for (Group group : ranked)
			System.out.printf("  %-12s %8.1f %s%n", group.getName(),
					group.getScore(),
					group.isActive() ? "" : "(eliminated)");

		List<PrisonerRef> podium = individualRanking();
		System.out.println();
		System.out.println("Individual ranking, top 3 (rule 6.3):");
		for (int i = 0; i < Math.min(3, podium.size()); i++)
			System.out.printf("  Top %d: %s (%s), avg %.1f per game%n",
					i + 1, podium.get(i).member.getStrategy().getSimpleName(),
					podium.get(i).group.getName(),
					podium.get(i).member.getAverageScore());

		Group winner;
		if (config.isEvolutionaryElimination()) {
			List<Group> survivors = activeGroups();
			winner = survivors.size() == 1 ? survivors.get(0) : ranked
					.get(0);
		} else {
			winner = ranked.get(0);
		}
		System.out.println();
		System.out.println("Tournament winner: " + winner.getName());
		System.out.println("Noise log (rule 9.3): " + simulator
				.getNoiseFlips() + " of " + simulator.getIntendedMoves()
				+ " intended moves were flipped.");
	}

	private static final class PrisonerRef {

		private final Group group;

		private final Member member;

		PrisonerRef(Group group, Member member) {
			this.group = group;
			this.member = member;
		}

	}

	private List<PrisonerRef> individualRanking() {
		List<PrisonerRef> ranking = new ArrayList<PrisonerRef>();
		for (Group group : groups)
			for (Member member : group.getMembers())
				if (member.getGames() > 0)
					ranking.add(new PrisonerRef(group, member));

		ranking.sort((r1, r2) -> Double.compare(r2.member
				.getAverageScore(), r1.member.getAverageScore()));

		// sudden death for tied podium places (rule 8.1)
		int guard = 0;
		int i = 0;
		while (i < ranking.size() && guard++ < SUDDEN_DEATH_GUARD) {
			int j = i;
			while (j + 1 < ranking.size()
					&& ranking.get(j + 1).member.getAverageScore() == ranking
							.get(i).member.getAverageScore())
				j++;
			if (j > i)
				suddenDeathIndividual(ranking, i, j);
			i = j + 1;
		}
		return ranking;
	}

	private void suddenDeathIndividual(List<PrisonerRef> ranking, int from,
			int to) {
		List<PrisonerRef> tied = ranking.subList(from, to + 1);
		Map<PrisonerRef, double[]> scores = new HashMap<PrisonerRef, double[]>();
		for (PrisonerRef ref : tied)
			scores.put(ref, new double[2]);

		for (int i = 0; i < tied.size(); i++) {
			for (int j = i + 1; j < tied.size(); j++) {
				PrisonerRef r1 = tied.get(i);
				PrisonerRef r2 = tied.get(j);
				GameSimulator.GameResult result = simulator.play(
						r1.member.getStrategy(), r2.member.getStrategy());
				double[] s1 = scores.get(r1);
				double[] s2 = scores.get(r2);
				s1[0] += result.getScoreFirst();
				s1[1]++;
				s2[0] += result.getScoreSecond();
				s2[1]++;
			}
		}
		tied.sort((r1, r2) -> {
			double[] s1 = scores.get(r1);
			double[] s2 = scores.get(r2);
			return Double.compare(s2[1] > 0 ? s2[0] / s2[1] : 0, s1[1] > 0
					? s1[0] / s1[1]
					: 0);
		});
	}

}
