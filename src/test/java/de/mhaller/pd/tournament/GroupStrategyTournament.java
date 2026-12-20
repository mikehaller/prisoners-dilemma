package de.mhaller.pd.tournament;

import de.mhaller.pd.AlwaysDefectPrisoner;
import de.mhaller.pd.APavlovPrisoner;
import de.mhaller.pd.CollectiveStrategyPrisoner;
import de.mhaller.pd.Fortress3Prisoner;
import de.mhaller.pd.Fortress4Prisoner;
import de.mhaller.pd.GenerousTitForTatPrisoner;
import de.mhaller.pd.GoByMajorityPrisoner;
import de.mhaller.pd.HandshakePrisoner;
import de.mhaller.pd.HardGoByMajorityPrisoner;
import de.mhaller.pd.PavlovPrisoner;
import de.mhaller.pd.PunisherPrisoner;
import de.mhaller.pd.SouthamptonPrisoner;
import de.mhaller.pd.TasakiPrisoner;
import de.mhaller.pd.TitForTatPrisoner;

/**
 * Second demo tournament: the group-based (Southampton tradition)
 * strategies — Handshake, Fortress3, Fortress4, CollectiveStrategy and
 * Southampton — register alongside classic strategies. No modifiers are
 * active: fixed 200-iteration games, no noise, no elimination, no
 * same-strategy exclusion (rule 2.1 default configuration).
 *
 * <p>
 * The "Kinship" group demonstrates rule 1.4 (duplicates allowed): its
 * two Southampton members never meet each other (rule 3.1 forbids
 * intra-group matches) but do meet the Southampton from the "Mixed"
 * group across groups. Note that the default master/slave roles are
 * assigned by each instance's no-arg constructor; the configurable
 * constructor exists for scenarios where roles are assigned
 * out-of-band, as in the original Southampton experiment.
 * </p>
 *
 * <p>
 * Run with {@code -Dpd.seed=42} for a reproducible tournament:
 * </p>
 *
 * <pre>
 * mvn test-compile
 * java -Dpd.seed=42 -cp target/classes:target/test-classes \
 *      de.mhaller.pd.tournament.GroupStrategyTournament
 * </pre>
 *
 * @author Mike Haller
 */
public final class GroupStrategyTournament {

	private GroupStrategyTournament() {
		// main class
	}

	/**
	 * Registers the groups and runs the tournament.
	 *
	 * @param args
	 *            unused
	 */
	public static void main(String[] args) {
		TournamentConfig config = new TournamentConfig();

		Tournament tournament = new Tournament(config);
		tournament.register("Kinship", SouthamptonPrisoner.class,
				SouthamptonPrisoner.class, HandshakePrisoner.class,
				CollectiveStrategyPrisoner.class, Fortress3Prisoner.class);
		tournament.register("Fortress", Fortress3Prisoner.class,
				Fortress4Prisoner.class, HandshakePrisoner.class);
		tournament.register("Mixed", SouthamptonPrisoner.class,
				CollectiveStrategyPrisoner.class, Fortress4Prisoner.class,
				TitForTatPrisoner.class);
		tournament.register("Classics", TitForTatPrisoner.class,
				GenerousTitForTatPrisoner.class, PavlovPrisoner.class);
		tournament.register("Hard", AlwaysDefectPrisoner.class,
				PunisherPrisoner.class, TasakiPrisoner.class);
		tournament.register("Adaptive", GoByMajorityPrisoner.class,
				HardGoByMajorityPrisoner.class, APavlovPrisoner.class);

		tournament.run();
	}

}
