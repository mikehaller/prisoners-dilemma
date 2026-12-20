package de.mhaller.pd.tournament;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import de.mhaller.pd.Prisoner;

/**
 * A registered tournament group (rules 1.1 - 1.4): 2 to 5 prisoners,
 * each registered with a fixed strategy class. A strategy class is
 * instantiated once per game, so prisoners never carry state between
 * games.
 *
 * <p>
 * Scoring (rules 6.1, 6.2): every member tracks its games played and
 * total points; the overall group score is the average of the members'
 * average scores per game, which keeps groups of different sizes
 * comparable. Within a round, the group's round score is the average of
 * its members' points earned in that round (used for elimination).
 * </p>
 *
 * @author Mike Haller
 */
public class Group {

	/** Minimum group size (rule 1.1). */
	public static final int MIN_SIZE = 2;

	/** Maximum group size (rule 1.1). */
	public static final int MAX_SIZE = 5;

	/**
	 * A single registered prisoner: its strategy and its score tracking.
	 */
	public static class Member {

		private final Class<? extends Prisoner> strategy;

		private int games;

		private double totalScore;

		private double roundScore;

		private Member(Class<? extends Prisoner> strategy) {
			this.strategy = strategy;
		}

		/**
		 * @return the strategy class registered at sign-up (rule 1.3)
		 */
		public Class<? extends Prisoner> getStrategy() {
			return strategy;
		}

		/**
		 * @return the number of games played so far
		 */
		public int getGames() {
			return games;
		}

		/**
		 * @return the total payoff-matrix points earned so far
		 */
		public double getTotalScore() {
			return totalScore;
		}

		/**
		 * @return the average points per game played (rule 6.1), or 0 if
		 *         no game has been played yet
		 */
		public double getAverageScore() {
			return games > 0 ? totalScore / games : 0;
		}

		/**
		 * @return the points earned in the current round
		 */
		public double getRoundScore() {
			return roundScore;
		}

		void record(double points) {
			games++;
			totalScore += points;
			roundScore += points;
		}

		void resetRound() {
			roundScore = 0;
		}

	}

	private final String name;

	private final List<Member> members;

	private boolean active = true;

	/**
	 * @param name
	 *            the group's display name
	 * @param strategies
	 *            the strategies of the group's prisoners (rule 1.1: 2 to
	 *            5; rule 1.4: duplicates allowed)
	 * @throws IllegalArgumentException
	 *             if the group size is outside [2, 5]
	 */
	public Group(String name, Class<? extends Prisoner>... strategies) {
		if (strategies.length < MIN_SIZE || strategies.length > MAX_SIZE)
			throw new IllegalArgumentException("group size must be in ["
					+ MIN_SIZE + ", " + MAX_SIZE + "]: "
					+ strategies.length);
		this.name = name;
		this.members = new ArrayList<Member>();
		for (Class<? extends Prisoner> strategy : strategies)
			members.add(new Member(strategy));
	}

	/**
	 * @return the group's display name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the registered members, in registration order
	 */
	public List<Member> getMembers() {
		return Collections.unmodifiableList(members);
	}

	/**
	 * @return {@code true} while the group takes part in the tournament
	 *         (rule 7.2: inactive after elimination)
	 */
	public boolean isActive() {
		return active;
	}

	void deactivate() {
		active = false;
	}

	/**
	 * The group's score (rule 6.2): the average of its members' average
	 * scores per game.
	 *
	 * @return the overall group score
	 */
	public double getScore() {
		double sum = 0;
		for (Member member : members)
			sum += member.getAverageScore();
		return sum / members.size();
	}

	/**
	 * The group's current round score: the average of its members' points
	 * earned in the current round.
	 *
	 * @return the round score, or 0 after {@link #resetRound()}
	 */
	public double getRoundScore() {
		double sum = 0;
		for (Member member : members)
			sum += member.getRoundScore();
		return sum / members.size();
	}

	void resetRound() {
		for (Member member : members)
			member.resetRound();
	}

	@Override
	public String toString() {
		return name;
	}

}
