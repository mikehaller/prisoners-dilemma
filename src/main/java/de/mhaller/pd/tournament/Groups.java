package de.mhaller.pd.tournament;

import java.util.Locale;

import de.mhaller.pd.APavlovPrisoner;
import de.mhaller.pd.AdaptiveTitForTatPrisoner;
import de.mhaller.pd.AlwaysDefectPrisoner;
import de.mhaller.pd.CollectiveStrategyPrisoner;
import de.mhaller.pd.Fortress3Prisoner;
import de.mhaller.pd.Fortress4Prisoner;
import de.mhaller.pd.GenerousTitForTatPrisoner;
import de.mhaller.pd.GoByMajorityPrisoner;
import de.mhaller.pd.HandshakePrisoner;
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
import de.mhaller.pd.SouthamptonPrisoner;
import de.mhaller.pd.TasakiPrisoner;
import de.mhaller.pd.TitForTatPrisoner;
import de.mhaller.pd.TwoTitsForTatPrisoner;

/**
 * Preset group registrations for the {@link Tournament}.
 *
 * <p>
 * Two presets are available:
 * </p>
 * <ul>
 * <li>{@link #DEMO}: six groups (Alpha to Zeta) of three or four
 * prisoners each, mixing the classic strategies — the lineup of the
 * original demo run with all modifiers.</li>
 * <li>{@link #KINSHIP}: six groups centred on the group-based
 * (Southampton tradition) strategies — Handshake, Fortress3, Fortress4,
 * CollectiveStrategy and Southampton — alongside classic strategies.
 * The "Kinship" group demonstrates rule 1.4 (duplicates allowed): its
 * two Southampton members never meet each other (rule 3.1 forbids
 * intra-group matches) but do meet the Southampton from the "Mixed"
 * group across groups.</li>
 * </ul>
 *
 * <p>
 * The presets only decide <em>which</em> groups play; the modifiers
 * (noise, unknown endgame, evolutionary elimination, same-strategy
 * exclusion) are configured separately via {@link TournamentConfig}.
 * </p>
 *
 * @author Mike Haller
 */
public final class Groups {

	/** Preset name of the classic-strategy demo lineup. */
	public static final String DEMO = "demo";

	/** Preset name of the group-strategy (Southampton tradition) lineup. */
	public static final String KINSHIP = "kinship";

	private Groups() {
		// utility class
	}

	/**
	 * Registers the groups of the given preset.
	 *
	 * @param tournament
	 *            the tournament to register the groups with
	 * @param preset
	 *            either {@link #DEMO} or {@link #KINSHIP},
	 *            case-insensitive
	 * @throws IllegalArgumentException
	 *             if the preset is unknown
	 */
	public static void register(Tournament tournament, String preset) {
		String normalized = preset.trim().toLowerCase(Locale.ROOT);
		if (DEMO.equals(normalized))
			registerDemo(tournament);
		else if (KINSHIP.equals(normalized))
			registerKinship(tournament);
		else
			throw new IllegalArgumentException("Unknown group preset: "
					+ preset + " (known: " + DEMO + ", " + KINSHIP + ")");
	}

	/**
	 * Registers the demo groups: Alpha to Zeta, three or four classic
	 * prisoners each.
	 *
	 * @param tournament
	 *            the tournament to register the groups with
	 */
	public static void registerDemo(Tournament tournament) {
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
	}

	/**
	 * Registers the group-strategy groups: Kinship, Fortress, Mixed,
	 * Classics, Hard and Adaptive.
	 *
	 * @param tournament
	 *            the tournament to register the groups with
	 */
	public static void registerKinship(Tournament tournament) {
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
	}

}
