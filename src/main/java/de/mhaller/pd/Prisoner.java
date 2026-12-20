package de.mhaller.pd;

/**
 * A strategy in the iterated Prisoner's Dilemma.
 *
 * <p>
 * In each round a prisoner chooses an {@link Answer} without knowing the
 * opponent's current choice. After every round the opponent's answer is
 * revealed via {@link #tellOpponentsResult(Answer)}, which strategies may
 * use to base their future choices on the opponent's behaviour.
 * </p>
 *
 * @author Mike Haller
 */
public interface Prisoner {

	/**
	 * Returns this prisoner's answer for the current round.
	 *
	 * @return {@link Answer#Cooperate} or {@link Answer#Defect}
	 */
	Answer choice();

	/**
	 * Informs this prisoner about the answer the opponent gave in the
	 * round that was just played.
	 *
	 * @param secondAnswer
	 *            the opponent's answer of the last round
	 */
	void tellOpponentsResult(Answer secondAnswer);

}
