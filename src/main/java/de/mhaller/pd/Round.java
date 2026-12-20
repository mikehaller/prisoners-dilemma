package de.mhaller.pd;

import java.util.IdentityHashMap;
import java.util.Map;

/**
 * A single round of a {@link Game}: collects the choices of both
 * prisoners, calculates their sentences according to the game rules and
 * reveals each prisoner's answer to the other.
 *
 * <p>
 * Sentences are looked up by prisoner identity ({@link IdentityHashMap}),
 * so equal-looking strategies never clash.
 * </p>
 *
 * @author Mike Haller
 */
public class Round {

	private Pair<Prisoner> prisoners;
	private Map<Prisoner, Answer> answers = new IdentityHashMap<Prisoner, Answer>();
	private Map<Prisoner, Sentence> sentences = new IdentityHashMap<Prisoner, Sentence>();

	/**
	 * @param prisoners
	 *            the two prisoners that play this round
	 */
	public Round(Pair<Prisoner> prisoners) {
		this.prisoners = prisoners;
	}

	/**
	 * Collects the current {@link Prisoner#choice() choices} of both
	 * prisoners.
	 */
	public void retrieveChoices() {
		for (Prisoner prisoner : prisoners) {
			answers.put(prisoner, prisoner.choice());
		}
	}

	/**
	 * Calculates and assigns the sentence of each prisoner according to
	 * the game rules, in order of priority: the mixed rule (first), the
	 * both-silent rule (second) and the both-defect rule (third).
	 *
	 * @throws IllegalStateException
	 *             if no rule applies (unreachable for valid answers)
	 */
	public void calculateSentences() {
		if (firstRule(prisoners.getFirst(), prisoners.getSecond()))
			return;

		if (secondRuleBothSilent(prisoners.getFirst(), prisoners.getSecond()))
			return;

		if (thirdRule(prisoners.getFirst(), prisoners.getSecond()))
			return;

		throw new IllegalStateException();
	}

	/**
	 * Tells each prisoner the answer the other prisoner gave in this
	 * round.
	 */
	public void tellEachOtherChoices() {
		Answer secondAnswer = answers.get(prisoners.getSecond());
		Answer firstAnswer = answers.get(prisoners.getFirst());

		prisoners.getFirst().tellOpponentsResult(secondAnswer);
		prisoners.getSecond().tellOpponentsResult(firstAnswer);
	}

	/**
	 * If each 'rats out' the other, each receives a three-month sentence.
	 *
	 * @param first
	 *            the first prisoner
	 * @param second
	 *            the second prisoner
	 * @return {@code true} if this rule applied (both defected), otherwise
	 *         {@code false}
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
	 *
	 * @param first
	 *            the first prisoner
	 * @param second
	 *            the second prisoner
	 * @return {@code true} if this rule applied (both cooperated), otherwise
	 *         {@code false}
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
	 * If one testifies against his partner (defects/betrays), and the other
	 * remains silent (cooperates/assists), the betrayer goes free and the one
	 * that remains silent receives the full one-year sentence.
	 *
	 * @param first
	 *            the first prisoner
	 * @param second
	 *            the second prisoner
	 * @return {@code true} if this rule applied (exactly one defected),
	 *         otherwise {@code false}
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

	/**
	 * Returns the sentence the given prisoner received in this round.
	 *
	 * @param prisoner
	 *            one of the two prisoners of this round
	 * @return the prisoner's sentence
	 */
	public Sentence getSentence(Prisoner prisoner) {
		return sentences.get(prisoner);
	}



}
