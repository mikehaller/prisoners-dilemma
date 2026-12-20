package de.mhaller.pd.tournament;

import de.mhaller.pd.Answer;

/**
 * The payoff matrix of the tournament (rule 4.2), in points (higher is
 * better), following the classic convention T=5, R=3, P=1, S=0:
 *
 * <table border="1">
 * <caption>Payoff matrix</caption>
 * <tr>
 * <th></th>
 * <th>opponent Cooperates</th>
 * <th>opponent Defects</th>
 * </tr>
 * <tr>
 * <th>self Cooperates</th>
 * <td>reward R = 3</td>
 * <td>sucker S = 0</td>
 * </tr>
 * <tr>
 * <th>self Defects</th>
 * <td>temptation T = 5</td>
 * <td>punishment P = 1</td>
 * </tr>
 * </table>
 *
 * <p>
 * The ordering T &gt; R &gt; P &gt; S and R &gt; (T+S)/2 is what makes
 * the stage game a Prisoner's Dilemma; the corresponding months-based
 * sentences of {@link de.mhaller.pd.Game} are R = 1 month, P = 3 months,
 * T = 0 months, S = 12 months.
 * </p>
 *
 * @author Mike Haller
 */
public final class Payoffs {

	/** Temptation payoff: defecting against a cooperator. */
	public static final int TEMPTATION = 5;

	/** Reward payoff: mutual cooperation. */
	public static final int REWARD = 3;

	/** Punishment payoff: mutual defection. */
	public static final int PUNISHMENT = 1;

	/** Sucker payoff: cooperating against a defector. */
	public static final int SUCKER = 0;

	private Payoffs() {
		// utility class
	}

	/**
	 * Returns the points this player receives for the given pair of
	 * answers.
	 *
	 * @param mine
	 *            my answer
	 * @param theirs
	 *            the opponent's answer
	 * @return the payoff-matrix score, one of {@link #TEMPTATION},
	 *         {@link #REWARD}, {@link #PUNISHMENT} or {@link #SUCKER}
	 * @throws IllegalArgumentException
	 *             if an answer is not a real move
	 */
	public static int score(Answer mine, Answer theirs) {
		if (mine == Answer.Cooperate) {
			if (theirs == Answer.Cooperate)
				return REWARD;
			if (theirs == Answer.Defect)
				return SUCKER;
		} else if (mine == Answer.Defect) {
			if (theirs == Answer.Cooperate)
				return TEMPTATION;
			if (theirs == Answer.Defect)
				return PUNISHMENT;
		}
		throw new IllegalArgumentException("invalid answer: " + mine
				+ " vs " + theirs);
	}

}
