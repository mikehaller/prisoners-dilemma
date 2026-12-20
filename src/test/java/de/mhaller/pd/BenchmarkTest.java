package de.mhaller.pd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Benchmark of all enabled {@link Prisoner} strategies.
 *
 * <p>
 * Every strategy is played against every other strategy (including itself)
 * for {@value #ROUNDS} rounds, and the total months of jail time served by
 * the first prisoner is accumulated per matchup. The results are printed
 * sorted by that total (ascending).
 * </p>
 *
 * <p>
 * Despite its name this class is not a JUnit test: it is executed via its
 * {@code main} method, e.g.
 * </p>
 *
 * <pre>
 * java -Dpd.seed=42 -cp target/classes:target/test-classes de.mhaller.pd.BenchmarkTest
 * </pre>
 *
 * <p>
 * Pass {@code -Dpd.seed=<long>} to make the probabilistic strategies
 * ({@link RandomPrisoner}, {@link JossPrisoner}, {@link RtftPrisoner},
 * {@link GenerousTitForTatPrisoner} and {@link RemorsefulProberPrisoner})
 * deterministic.
 * </p>
 *
 * <p>
 * Strategies in this run: AlwaysCooperate, AlwaysDefect, Random,
 * TitForTat, Mistrust, Spite, Pavlov, Prober, PerKind, PerNasty,
 * GoByMajority, Punisher, TwoTitsForTat, Tasaki, HardGoByMajority, Joss,
 * RTFT, GenerousTitForTat, Upset, LimitedGrudge, GradualTitForTat, TTFT,
 * HardMajority, RemorsefulProber, SoftGrudger, FirmButFair,
 * ContriteTitForTat, HardTitForTat, AdaptiveTitForTat, Adaptive,
 * APavlov, OmegaTitForTat, Handshake, Fortress3, Fortress4,
 * CollectiveStrategy and Southampton. See
 * {@code docs/BENCHMARK.md} for documented results.
 * </p>
 *
 * @author Mike Haller
 */
public class BenchmarkTest {

	/** Number of rounds played in each matchup. */
	public static final int ROUNDS = 1000;

	/**
	 * Runs the benchmark: plays every ordered strategy pair for
	 * {@value #ROUNDS} rounds and prints the accumulated months of the
	 * first prisoner per matchup, sorted ascending.
	 *
	 * @param args
	 *            unused
	 * @throws Exception
	 *             if a strategy class cannot be instantiated
	 */
	public static void main(String[] args) throws Exception {
		List<Class<? extends Prisoner>> strategies = new ArrayList<Class<? extends Prisoner>>();
		strategies.add(AlwaysCooperatePrisoner.class);
		strategies.add(AlwaysDefectPrisoner.class);
		strategies.add(RandomPrisoner.class);
		strategies.add(TitForTatPrisoner.class);
		strategies.add(MistrustPrisoner.class);
		strategies.add(SpitePrisoner.class);
		strategies.add(PavlovPrisoner.class);
		strategies.add(ProberPrisoner.class);
		strategies.add(PerKindPrisoner.class);
		strategies.add(PerNastyPrisoner.class);
		strategies.add(GoByMajorityPrisoner.class);
		strategies.add(PunisherPrisoner.class);
		strategies.add(TwoTitsForTatPrisoner.class);
		strategies.add(TasakiPrisoner.class);
		strategies.add(HardGoByMajorityPrisoner.class);
		strategies.add(JossPrisoner.class);
		strategies.add(RtftPrisoner.class);
		strategies.add(GenerousTitForTatPrisoner.class);
		strategies.add(UpsetPrisoner.class);
		strategies.add(LimitedGrudgePrisoner.class);
		strategies.add(GradualTitForTatPrisoner.class);
		strategies.add(TtftPrisoner.class);
		strategies.add(HardMajorityPrisoner.class);
		strategies.add(RemorsefulProberPrisoner.class);
		strategies.add(SoftGrudgerPrisoner.class);
		strategies.add(FirmButFairPrisoner.class);
		strategies.add(ContriteTitForTatPrisoner.class);
		strategies.add(HardTitForTatPrisoner.class);
		strategies.add(AdaptiveTitForTatPrisoner.class);
		strategies.add(AdaptivePrisoner.class);
		strategies.add(APavlovPrisoner.class);
		strategies.add(OmegaTitForTatPrisoner.class);
		strategies.add(HandshakePrisoner.class);
		strategies.add(Fortress3Prisoner.class);
		strategies.add(Fortress4Prisoner.class);
		strategies.add(CollectiveStrategyPrisoner.class);
		strategies.add(SouthamptonPrisoner.class);

		Map<Object, AtomicInteger> sentences = new HashMap<Object, AtomicInteger>();

		// Kein Anfangsverdacht ^^ (no initial suspicion: all prisoners start neutral)
		for (Class<? extends Prisoner> first : strategies) {
			for (Class<? extends Prisoner> second : strategies) {
				Prisoner p1 = first.newInstance();
				Prisoner p2 = second.newInstance();
				Game game = new Game(new Pair<Prisoner>(p1, p2));
				for (int i = 0; i < ROUNDS; i++) {
					Round round = game.deal();

					String key = p1.getClass().getSimpleName() + " vs " +p2.getClass().getSimpleName();
					int val1 = round.getSentence(p1).months();

					record(sentences, key, val1 );
				}
			}
		}

		List<Entry<?,AtomicInteger>> f = new ArrayList<Entry<?,AtomicInteger>>(sentences.entrySet());
		Collections.sort(f,new IntComp());
		for (Entry entry : f) {
			System.out.printf("%s\t\t=> %s\n", entry.getKey(), entry.getValue());
		}

	}

	/**
	 * Accumulates the given months into the total recorded for the given
	 * matchup key, creating the total on first occurrence.
	 *
	 * @param sentences
	 *            the accumulated totals per matchup
	 * @param key
	 *            the matchup, e.g. {@code "TitForTatPrisoner vs PavlovPrisoner"}
	 * @param addValue
	 *            the months served in the current round
	 */
	protected static void record(Map<Object, AtomicInteger> sentences, String key, int addValue) {
		if (!sentences.containsKey(key))
			sentences.put(key, new AtomicInteger());
		sentences.get(key).addAndGet(addValue);
	}

}
