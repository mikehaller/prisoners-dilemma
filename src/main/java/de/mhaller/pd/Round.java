package de.mhaller.pd;

import java.util.IdentityHashMap;
import java.util.Map;

public class Round {

	private Pair<Prisoner> prisoners;
	private Map<Prisoner, Answer> answers = new IdentityHashMap<Prisoner, Answer>();
	private Map<Prisoner, Sentence> sentences = new IdentityHashMap<Prisoner, Sentence>();

	public Round(Pair<Prisoner> prisoners) {
		this.prisoners = prisoners;
	}

	public void retrieveChoices() {
		for (Prisoner prisoner : prisoners) {
			answers.put(prisoner, prisoner.choice());
		}
	}

	public void calculateSentences() {
		if (firstRule(prisoners.getFirst(), prisoners.getSecond()))
			return;
		
		if (secondRuleBothSilent(prisoners.getFirst(), prisoners.getSecond()))
			return;
		
		if (thirdRule(prisoners.getFirst(), prisoners.getSecond()))
			return;
		
		throw new IllegalStateException();
	}
	
	public void tellEachOtherChoices() {
		Answer secondAnswer = answers.get(prisoners.getSecond());
		Answer firstAnswer = answers.get(prisoners.getFirst());
		
		prisoners.getFirst().tellOpponentsResult(secondAnswer);
		prisoners.getSecond().tellOpponentsResult(firstAnswer);
	}
	
	/**
	 * If each 'rats out' the other, each receives a three-month sentence.
	 */
	private boolean thirdRule(Prisoner first, Prisoner second) {
		if (answers.get(first) == Answer.Defect && answers.get(second) == Answer.Defect) {
			sentences.put(first, Game.THREE_MONTH_SENTENCE);
			sentences.put(second, Game.THREE_MONTH_SENTENCE);
			return true;
		}
		return false;
	}

	/**
	 * If both remain silent, both are sentenced to only one month in jail for a
	 * minor charge.
	 */
	private boolean secondRuleBothSilent(Prisoner first, Prisoner second) {
		if (answers.get(first) == Answer.Cooperate && answers.get(second) == Answer.Cooperate) {
			sentences.put(first, Game.MINOR_CHARGE);
			sentences.put(second, Game.MINOR_CHARGE);
			return true;
		}
		return false;
	}

	/**
	 * if one testifies against his partner (defects/betrays), and the other
	 * remains silent (cooperates/assists), the betrayer goes free and the one
	 * that remains silent receives the full one-year sentence.
	 * 
	 * @param first
	 *            TODO
	 */
	private boolean firstRule(Prisoner first, Prisoner second) {
		if (answers.get(first) == Answer.Defect && answers.get(second) == Answer.Cooperate) {
			sentences.put(first, Game.FREE);
			sentences.put(second, Game.FULL_CHARGE);
			return true;
		} 
		if (answers.get(second) == Answer.Defect && answers.get(first) == Answer.Cooperate) {
			sentences.put(first, Game.FULL_CHARGE);
			sentences.put(second, Game.FREE);
			return true;
		}
		return false;
	}

	public Sentence getSentence(Prisoner prisoner) {
		return sentences.get(prisoner);
	}

	

}
