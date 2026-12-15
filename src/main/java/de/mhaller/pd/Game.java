package de.mhaller.pd;

public class Game {

	public static final Sentence FREE = new Sentence();
	public static final Sentence MINOR_CHARGE = new Sentence(new Months(1));
	public static final Sentence THREE_MONTH_SENTENCE = new Sentence(new Months(3));
	public static final Sentence FULL_CHARGE = new Sentence(new Months(12));

	private final Pair<Prisoner> pair;

	public Game(Pair<Prisoner> pair) {
		super();
		this.pair = pair;
	}

	public Round deal() {
		Round round = new Round(pair);
		round.retrieveChoices();
		round.calculateSentences();
		round.tellEachOtherChoices();
		return round;
	}

}
