package de.mhaller.pd.tournament;

import de.mhaller.pd.AdaptiveTitForTatPrisoner;
import de.mhaller.pd.AlwaysCooperatePrisoner;
import de.mhaller.pd.AlwaysDefectPrisoner;
import de.mhaller.pd.APavlovPrisoner;
import de.mhaller.pd.GoByMajorityPrisoner;
import de.mhaller.pd.GenerousTitForTatPrisoner;
import de.mhaller.pd.HardGoByMajorityPrisoner;
import de.mhaller.pd.HardTitForTatPrisoner;
import de.mhaller.pd.JossPrisoner;
import de.mhaller.pd.LimitedGrudgePrisoner;
import de.mhaller.pd.OmegaTitForTatPrisoner;
import de.mhaller.pd.PavlovPrisoner;
import de.mhaller.pd.ProberPrisoner;
import de.mhaller.pd.PunisherPrisoner;
import de.mhaller.pd.RandomPrisoner;
import de.mhaller.pd.SoftGrudgerPrisoner;
import de.mhaller.pd.TasakiPrisoner;
import de.mhaller.pd.TitForTatPrisoner;
import de.mhaller.pd.TwoTitsForTatPrisoner;

/**
 * Demo run of the group tournament: six groups of three or four
 * prisoners register a selection of the implemented strategies, and the
 * tournament is played with <em>all</em> optional modifiers active
 * (unknown endgame, 5% noise, evolutionary elimination,
 * same-strategy exclusion).
 *
 * <p>
 * Run with {@code -Dpd.seed=42} for a reproducible tournament:
 * </p>
 *
 * <pre>
 * mvn test-compile
 * java -Dpd.seed=42 -cp target/classes:target/test-classes \
 *      de.mhaller.pd.tournament.DemoTournament
 * </pre>
 *
 * @author Mike Haller
 */
public final class DemoTournament {

	private DemoTournament() {
		// main class
	}

	/**
	 * Registers the demo groups and runs the tournament.
	 *
	 * @param args
	 *            unused
	 */
	public static void main(String[] args) {
		TournamentConfig config = new TournamentConfig()
				.unknownEndgame(true).noise(0.05)
				.evolutionaryElimination(true)
				.sameStrategyExclusion(true);

		Tournament tournament = new Tournament(config);
		tournament.register("Alpha", TitForTatPrisoner.class,
				GenerousTitForTatPrisoner.class, PavlovPrisoner.class);
		tournament.register("Beta", PunisherPrisoner.class,
				TasakiPrisoner.class, LimitedGrudgePrisoner.class);
		tournament.register("Gamma", AlwaysDefectPrisoner.class,
				HardTitForTatPrisoner.class);
		tournament.register("Delta", GoByMajorityPrisoner.class,
				HardGoByMajorityPrisoner.class, TwoTitsForTatPrisoner.class);
		tournament.register("Epsilon", RandomPrisoner.class,
				JossPrisoner.class, ProberPrisoner.class);
		tournament.register("Zeta", APavlovPrisoner.class,
				OmegaTitForTatPrisoner.class, SoftGrudgerPrisoner.class,
				AdaptiveTitForTatPrisoner.class);

		tournament.run();
	}

}