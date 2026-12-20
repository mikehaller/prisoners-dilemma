package de.mhaller.pd;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * A spiteful prisoner with a forgiving window. Its strict-polarity
 * cousin is Hard Tit for Tat (HTFT), implemented by
 * {@link HardTitForTatPrisoner}.
 *
 * <p>
 * Spite opens cooperatively (nice, like TitForTat) and then cooperates if
 * the opponent has cooperated anywhere within a sliding window of its most
 * recent answers; it defects otherwise. "Recently" is therefore not just
 * the very last move but any of the last {@link #DEFAULT_WINDOW} moves by
 * default, so a single recent cooperative gesture is enough to earn
 * Spite's cooperation for the next round.
 * </p>
 *
 * <p>
 * This differs from {@link MistrustPrisoner} (defects first, then mirrors
 * the last move) and {@link PunisherPrisoner} (never forgives).
 * </p>
 *
 * @author Mike Haller
 */
public class SpitePrisoner extends AbstractPrisoner {

	/** Number of the opponent's most recent answers that count as "recent". */
	public static final int DEFAULT_WINDOW = 3;

	private final int window;

	private final Deque<Answer> recentOpponentAnswers = new ArrayDeque<Answer>();

	/**
	 * Creates a Spite prisoner with the {@link #DEFAULT_WINDOW}.
	 */
	public SpitePrisoner() {
		this(DEFAULT_WINDOW);
	}

	/**
	 * @param window
	 *            the number of the opponent's most recent answers that
	 *            count as "recently cooperated"
	 * @throws IllegalArgumentException
	 *             if the window is smaller than one
	 */
	public SpitePrisoner(int window) {
		if (window < 1)
			throw new IllegalArgumentException("window must be >= 1: " + window);
		this.window = window;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * In addition to recording the answer in the base class, the answer is
	 * pushed onto the sliding window; answers older than the window are
	 * dropped.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		recentOpponentAnswers.addLast(lastOpponentsAnswer);
		while (recentOpponentAnswers.size() > window)
			recentOpponentAnswers.pollFirst();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates in the very first round (cooperative opening), otherwise
	 * cooperates if at least one answer within the window was
	 * {@link Answer#Cooperate} and defects otherwise.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (recentOpponentAnswers.isEmpty())
			return Answer.Cooperate;
		for (Answer answer : recentOpponentAnswers) {
			if (answer == Answer.Cooperate)
				return Answer.Cooperate;
		}
		return Answer.Defect;
	}

}
