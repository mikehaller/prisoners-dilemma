package de.mhaller.pd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Registry of all implemented {@link Prisoner} strategies.
 *
 * <p>
 * The registry maps the human-readable strategy names used across the
 * documentation (and accepted by the command line interface, see
 * {@code de.mhaller.pd.cli.Cli}) to their implementation classes. Names
 * are resolved case-insensitively and with or without the {@code
 * Prisoner} suffix, so {@code TitForTat}, {@code titfortat} and
 * {@code TitForTatPrisoner} all denote the same strategy.
 * </p>
 *
 * @author Mike Haller
 */
public final class Strategies {

	/** The registered strategies by name, in documentation order. */
	private static final Map<String, Class<? extends Prisoner>> BY_NAME = new LinkedHashMap<String, Class<? extends Prisoner>>();

	static {
		add("AlwaysCooperate", AlwaysCooperatePrisoner.class);
		add("AlwaysDefect", AlwaysDefectPrisoner.class);
		add("Random", RandomPrisoner.class);
		add("TitForTat", TitForTatPrisoner.class);
		add("Pavlov", PavlovPrisoner.class);
		add("Spite", SpitePrisoner.class);
		add("PerKind", PerKindPrisoner.class);
		add("PerNasty", PerNastyPrisoner.class);
		add("Punisher", PunisherPrisoner.class);
		add("GoByMajority", GoByMajorityPrisoner.class);
		add("Mistrust", MistrustPrisoner.class);
		add("Prober", ProberPrisoner.class);
		add("TwoTitsForTat", TwoTitsForTatPrisoner.class);
		add("Tasaki", TasakiPrisoner.class);
		add("HardGoByMajority", HardGoByMajorityPrisoner.class);
		add("Joss", JossPrisoner.class);
		add("Rtft", RtftPrisoner.class);
		add("GenerousTitForTat", GenerousTitForTatPrisoner.class);
		add("GradualTitForTat", GradualTitForTatPrisoner.class);
		add("Upset", UpsetPrisoner.class);
		add("LimitedGrudge", LimitedGrudgePrisoner.class);
		add("Ttft", TtftPrisoner.class);
		add("HardMajority", HardMajorityPrisoner.class);
		add("RemorsefulProber", RemorsefulProberPrisoner.class);
		add("SoftGrudger", SoftGrudgerPrisoner.class);
		add("FirmButFair", FirmButFairPrisoner.class);
		add("ContriteTitForTat", ContriteTitForTatPrisoner.class);
		add("HardTitForTat", HardTitForTatPrisoner.class);
		add("AdaptiveTitForTat", AdaptiveTitForTatPrisoner.class);
		add("Adaptive", AdaptivePrisoner.class);
		add("APavlov", APavlovPrisoner.class);
		add("OmegaTitForTat", OmegaTitForTatPrisoner.class);
		add("ProbabilityCooperator", ProbabilityCooperatorPrisoner.class);
		add("Handshake", HandshakePrisoner.class);
		add("Fortress3", Fortress3Prisoner.class);
		add("Fortress4", Fortress4Prisoner.class);
		add("CollectiveStrategy", CollectiveStrategyPrisoner.class);
		add("Southampton", SouthamptonPrisoner.class);
	}

	private Strategies() {
		// utility class
	}

	private static void add(String name, Class<? extends Prisoner> clazz) {
		BY_NAME.put(name, clazz);
	}

	/**
	 * @return an unmodifiable list of all registered strategy names, in
	 *         registry order
	 */
	public static List<String> names() {
		return Collections.unmodifiableList(new ArrayList<String>(BY_NAME.keySet()));
	}

	/**
	 * @return an unmodifiable list of all registered strategy classes, in
	 *         registry order
	 */
	public static List<Class<? extends Prisoner>> all() {
		return Collections.unmodifiableList(new ArrayList<Class<? extends Prisoner>>(BY_NAME.values()));
	}

	/**
	 * The strategies participating in the round-robin benchmark: all
	 * registered strategies except {@link ProbabilityCooperatorPrisoner},
	 * whose default cooperation probability of 0.5 duplicates
	 * {@link RandomPrisoner}.
	 *
	 * @return an unmodifiable list of benchmark strategy classes
	 */
	public static List<Class<? extends Prisoner>> benchmarkSet() {
		List<Class<? extends Prisoner>> set = new ArrayList<Class<? extends Prisoner>>(BY_NAME.values());
		set.remove(ProbabilityCooperatorPrisoner.class);
		return Collections.unmodifiableList(set);
	}

	/**
	 * Resolves a strategy by name. The name is matched case-insensitively
	 * and with or without the {@code Prisoner} suffix.
	 *
	 * @param name
	 *            the strategy name, e.g. {@code TitForTat}
	 * @return the strategy class
	 * @throws IllegalArgumentException
	 *             if no strategy is registered under the given name
	 */
	public static Class<? extends Prisoner> byName(String name) {
		String trimmed = name.trim();
		Class<? extends Prisoner> clazz = BY_NAME.get(trimmed);
		if (clazz == null)
			clazz = BY_NAME.get(trimmed + "Prisoner");
		if (clazz == null) {
			String lowered = trimmed.toLowerCase(Locale.ROOT);
			for (Map.Entry<String, Class<? extends Prisoner>> entry : BY_NAME.entrySet()) {
				String key = entry.getKey().toLowerCase(Locale.ROOT);
				if (key.equals(lowered) || key.equals(lowered + "prisoner")) {
					clazz = entry.getValue();
					break;
				}
			}
		}
		if (clazz == null)
			throw new IllegalArgumentException("Unknown strategy: " + name
					+ " (known: " + String.join(", ", BY_NAME.keySet()) + ")");
		return clazz;
	}

}
