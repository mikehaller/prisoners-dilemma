package de.mhaller.pd;

import java.util.Random;

/**
 * RTFT (Randomized Tit-for-Tat), one of the classic
 * <em>Strategenkollektive</em>: it plays
 * {@link TitForTatPrisoner} on odd rounds and a random answer on even
 * rounds. Do not confuse this acronym with RTFT as <em>Reverse Tit for
 * Tat</em> (our {@link UpsetPrisoner}) used in other strategy catalogs.
 * rounds.
 *
 * <p>
 * The random interleaving makes RTFT unpredictable for deterministic
 * exploiters while keeping the cooperative tit-for-tat core on every other
 * round.
 * </p>
 *
 * <p>
 * Non-deterministic by default; set the {@code pd.seed} system property
 * (see {@link Seeds}) for reproducible behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public class RtftPrisoner extends AbstractPrisoner {

	private final Random rnd = Seeds.create();

	private int roundsPlayed;

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * On odd rounds (1, 3, 5, ...) plays tit-for-tat; on even rounds plays
	 * a random answer.
	 * </p>
	 */
	@Override
	public Answer choice() {
		roundsPlayed++;
		if (roundsPlayed % 2 == 1) {
			Answer last = getLastOpponentsAnswer();
			return last == Answer.None ? Answer.Cooperate : last;
		}
		return rnd.nextBoolean() ? Answer.Cooperate : Answer.Defect;
	}

}
