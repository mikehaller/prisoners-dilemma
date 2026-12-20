package de.mhaller.pd;

/**
 * The possible answers a prisoner may give in a single round of the
 * iterated Prisoner's Dilemma.
 *
 * @author Mike Haller
 */
public enum Answer {
	/** Betray the partner: testify against him to go free. */
	Defect,
	/** Remain silent and assist the partner. */
	Cooperate,
	/** No answer yet (e.g. before the first round has been played). */
	None
}
