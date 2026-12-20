package de.mhaller.pd;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The "hard" variant of {@link GoByMajorityPrisoner}: it decides based on
 * a sliding window of the opponent's most recent answers instead of the
 * whole history, and it defects on ties.
 *
 * <p>
 * By default the window holds the last {@link #DEFAULT_WINDOW} answers.
 * Because recent behaviour counts, this strategy recovers from early
 * betrayals, unlike the lifetime-counting {@code GoByMajorityPrisoner}.
 * </p>
 *
 * @author Mike Haller
 */
public class HardGoByMajorityPrisoner extends AbstractPrisoner {

	/** Default window size, as used by Axelrod's "Hard Go By Majority 5". */
	public static final int DEFAULT_WINDOW = 5;

	private final int window;

	private final Deque<Answer> recentOpponentAnswers = new ArrayDeque<Answer>();

	private int cooperates;
	private int defections;

	/**
	 * Creates a hard go-by-majority prisoner with the
	 * {@link #DEFAULT_WINDOW}.
	 */
	public HardGoByMajorityPrisoner() {
		this(DEFAULT_WINDOW);
	}

	/**
	 * @param window
	 *            the number of the opponent's most recent answers that
	 *            count towards the majority
	 * @throws IllegalArgumentException
	 *             if the window is smaller than one
	 */
	public HardGoByMajorityPrisoner(int window) {
		if (window < 1)
			throw new IllegalArgumentException("window must be >= 1: " + window);
		this.window = window;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates if strictly more answers within the window were
	 * {@link Answer#Cooperate} than {@link Answer#Defect}; defects
	 * otherwise (ties go to defection, hence "hard").
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (recentOpponentAnswers.isEmpty())
			return Answer.Cooperate;
		return cooperates > defections ? Answer.Cooperate : Answer.Defect;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Adds the answer to the sliding window and drops the oldest answer
	 * once the window is full.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		if (lastOpponentsAnswer == Answer.Cooperate)
			cooperates++;
		else if (lastOpponentsAnswer == Answer.Defect)
			defections++;
		recentOpponentAnswers.addLast(lastOpponentsAnswer);
		if (recentOpponentAnswers.size() > window) {
			Answer oldest = recentOpponentAnswers.pollFirst();
			if (oldest == Answer.Cooperate)
				cooperates--;
			else if (oldest == Answer.Defect)
				defections--;
		}
	}

}
