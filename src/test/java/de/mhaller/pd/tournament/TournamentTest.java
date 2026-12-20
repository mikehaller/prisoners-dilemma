package de.mhaller.pd.tournament;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import de.mhaller.pd.AlwaysCooperatePrisoner;
import de.mhaller.pd.AlwaysDefectPrisoner;
import de.mhaller.pd.TitForTatPrisoner;

/**
 * Tests for the tournament implementation.
 *
 * @author Mike Haller
 */
public class TournamentTest {

	/**
	 * Verifies the payoff matrix (rule 4.2).
	 */
	@Test
	public void testPayoffs() {
		assertEquals(Payoffs.REWARD,
				Payoffs.score(de.mhaller.pd.Answer.Cooperate,
						de.mhaller.pd.Answer.Cooperate));
		assertEquals(Payoffs.TEMPTATION,
				Payoffs.score(de.mhaller.pd.Answer.Defect,
						de.mhaller.pd.Answer.Cooperate));
		assertEquals(Payoffs.PUNISHMENT,
				Payoffs.score(de.mhaller.pd.Answer.Defect,
						de.mhaller.pd.Answer.Defect));
		assertEquals(Payoffs.SUCKER,
				Payoffs.score(de.mhaller.pd.Answer.Cooperate,
						de.mhaller.pd.Answer.Defect));
	}

	/**
	 * Verifies the group size limits (rule 1.1).
	 */
	@Test(expected = IllegalArgumentException.class)
	public void testGroupTooSmall() {
		new Group("solo", AlwaysDefectPrisoner.class);
	}

	/**
	 * Verifies the group size limits (rule 1.1).
	 */
	@Test(expected = IllegalArgumentException.class)
	public void testGroupTooBig() {
		new Group("mob", AlwaysDefectPrisoner.class,
				AlwaysDefectPrisoner.class, AlwaysDefectPrisoner.class,
				AlwaysDefectPrisoner.class, AlwaysDefectPrisoner.class,
				AlwaysDefectPrisoner.class);
	}

	/**
	 * Verifies a deterministic all-defect vs. all-cooperate game: the
	 * defector earns the temptation every iteration, the cooperator the
	 * sucker score (rules 4.1 - 4.3).
	 */
	@Test
	public void testDeterministicGame() {
		TournamentConfig config = new TournamentConfig()
				.baseIterations(10);
		GameSimulator simulator = new GameSimulator(config);
		GameSimulator.GameResult result = simulator.play(
				AlwaysDefectPrisoner.class, AlwaysCooperatePrisoner.class);
		assertEquals(10 * Payoffs.TEMPTATION, result.getScoreFirst(), 0);
		assertEquals(10 * Payoffs.SUCKER, result.getScoreSecond(), 0);
		assertEquals(10, result.getIterations());
	}

	/**
	 * Verifies that a full tournament with elimination ends with exactly
	 * one active group and produces a sensible individual ranking
	 * (rules 6, 7).
	 */
	@Test
	public void testTournamentWithElimination() {
		System.setProperty("pd.seed", "42");
		try {
			TournamentConfig config = new TournamentConfig()
					.baseIterations(20).evolutionaryElimination(true);
			Tournament tournament = new Tournament(config);
			tournament.register("Nice", AlwaysCooperatePrisoner.class,
					TitForTatPrisoner.class);
			tournament.register("Mean", AlwaysDefectPrisoner.class,
					AlwaysDefectPrisoner.class);
			tournament.register("Mixed", TitForTatPrisoner.class,
					AlwaysDefectPrisoner.class);

			tournament.run();

			List<Group> groups = tournament.getGroups();
			int active = 0;
			for (Group group : groups)
				if (group.isActive())
					active++;
			assertEquals(1, active);
		} finally {
			System.clearProperty("pd.seed");
		}
	}

	/**
	 * Verifies that the Noise modifier flips moves at roughly the
	 * configured rate and that the organizer logs them (rules 9.3).
	 */
	@Test
	public void testNoiseLog() {
		System.setProperty("pd.seed", "42");
		try {
			TournamentConfig config = new TournamentConfig()
					.baseIterations(1000).noise(0.5);
			GameSimulator simulator = new GameSimulator(config);
			simulator.play(TitForTatPrisoner.class,
					AlwaysCooperatePrisoner.class);
			assertTrue("too few flips: " + simulator.getNoiseFlips(),
					simulator.getNoiseFlips() > 700);
			assertTrue("too many flips: " + simulator.getNoiseFlips(),
					simulator.getNoiseFlips() < 1300);
			assertEquals(2000, simulator.getIntendedMoves());
		} finally {
			System.clearProperty("pd.seed");
		}
	}

	/**
	 * Verifies that the Same-Strategy Exclusion variant blocks matchups
	 * between identical strategies (rule 3.2): each defector group member
	 * plays only against the non-defector opponent.
	 */
	@Test
	public void testSameStrategyExclusion() {
		System.setProperty("pd.seed", "42");
		try {
			TournamentConfig config = new TournamentConfig()
					.baseIterations(10).sameStrategyExclusion(true);
			Tournament tournament = new Tournament(config);
			Group a = tournament.register("A", AlwaysDefectPrisoner.class,
					AlwaysCooperatePrisoner.class);
			Group b = tournament.register("B", AlwaysDefectPrisoner.class,
					TitForTatPrisoner.class);

			// drives the pairing logic (prints the standings)
			tournament.run();

			// without exclusion each defector would play 2 games
			assertEquals(1, a.getMembers().get(0).getGames());
			assertEquals(1, b.getMembers().get(0).getGames());

			// A's defector met B's TitForTat: temptation in the first
			// round (TFT opens with cooperation), punishment afterwards.
			assertEquals(Payoffs.TEMPTATION + 9 * Payoffs.PUNISHMENT,
					a.getMembers().get(0).getTotalScore(), 0);
			// B's TitForTat met A's AlwaysCooperate (reward every round)
			// and A's AlwaysDefect (sucker once, punishment afterwards).
			assertEquals(10 * Payoffs.REWARD + Payoffs.SUCKER
					+ 9 * Payoffs.PUNISHMENT,
					b.getMembers().get(1).getTotalScore(), 0);
		} finally {
			System.clearProperty("pd.seed");
		}
	}

}
