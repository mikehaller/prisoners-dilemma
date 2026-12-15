package de.mhaller.pd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

public class BenchmarkTest {

	public static void main(String[] args) throws Exception {
		List<Class<? extends Prisoner>> strategies = new ArrayList<Class<? extends Prisoner>>();
//		strategies.add(AlwaysCooperatePrisoner.class);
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
		
//		strategies.add(PunisherPrisoner.class);

		Map<Object, AtomicInteger> sentences = new HashMap<Object, AtomicInteger>();

		// Kein Anfangsverdacht ^^
		for (Class<? extends Prisoner> first : strategies) {
			for (Class<? extends Prisoner> second : strategies) {
				Prisoner p1 = first.newInstance();
				Prisoner p2 = second.newInstance();
				Game game = new Game(new Pair<Prisoner>(p1, p2));
				for (int i = 0; i < 1000; i++) {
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

	protected static void record(Map<Object, AtomicInteger> sentences, String key, int addValue) {
		if (!sentences.containsKey(key))
			sentences.put(key, new AtomicInteger());		
		sentences.get(key).addAndGet(addValue);
	}

}
