package de.mhaller.pd;

/**
 * An iterated Prisoner's Dilemma game between two prisoners.
 *
 * <p>
 * A game is played by repeatedly calling {@link #deal()}, which plays one
 * round: both prisoners choose, the sentences are calculated according to
 * the game rules and both prisoners learn the opponent's answer.
 * </p>
 *
 * <p>
 * The game rules (see {@link Round}):
 * </p>
 * <ul>
 * <li>both stay silent (Cooperate): one month each</li>
 * <li>both rat each other out (Defect): three months each</li>
 * <li>one rats, the other stays silent: the betrayer goes free, the
 * silent one serves the full twelve months</li>
 * </ul>
 *
 * @author Mike Haller
 */
public class Game {

	/** A prisoner goes free (zero months). */
	public static final Sentence FREE = new Sentence();
	/** One month for a minor charge. */
	public static final Sentence MINOR_CHARGE = new Sentence(new Months(1));
	/** Three months for mutually ratting each other out. */
	public static final Sentence THREE_MONTH_SENTENCE = new Sentence(new Months(3));
	/** The full charge of twelve months. */
	public static final Sentence FULL_CHARGE = new Sentence(new Months(12));

	private final Pair<Prisoner> pair;

	/**
	 * @param pair
	 *            the two prisoners that play this game
	 */
	public Game(Pair<Prisoner> pair) {
		super();
		this.pair = pair;
	}

	/**
	 * Plays one round of the game: both prisoners choose their answers, the
	 * sentences are calculated and both prisoners are told the opponent's
	 * answer.
	 *
	 * @return the round that has just been played, including the sentences
	 */
	public Round deal() {
		Round round = new Round(pair);
		round.retrieveChoices();
		round.calculateSentences();
		round.tellEachOtherChoices();
		return round;
	}

}
