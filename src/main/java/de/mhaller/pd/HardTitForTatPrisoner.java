package de.mhaller.pd;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Hard Tit for Tat (HTFT): cooperates on the first move and defects if
 * the opponent has defected on <em>any</em> of the previous
 * {@link #DEFAULT_WINDOW} moves; otherwise it cooperates.
 *
 * <p>
 * This is the strict-polarity cousin of {@link SpitePrisoner}: Spite
 * cooperates while any of its recent window holds a cooperation, HTFT
 * cooperates only while none of its recent window holds a defection.
 * </p>
 *
 * @author Mike Haller
 */
public class HardTitForTatPrisoner extends AbstractPrisoner {

	/** Default window size. */
	public static final int DEFAULT_WINDOW = 3;

	private final Deque<Answer> window = new ArrayDeque<Answer>();

	private final int windowSize;

	/**
	 * Creates a prisoner with window size {@link #DEFAULT_WINDOW}.
	 */
	public HardTitForTatPrisoner() {
		this(DEFAULT_WINDOW);
	}

	/**
	 * @param window
	 *            number of the opponent's last moves that are considered
	 * @throws IllegalArgumentException
	 *             if the window is smaller than one
	 */
	public HardTitForTatPrisoner(int window) {
		if (window < 1)
			throw new IllegalArgumentException(
					"window must be >= 1: " + window);
		this.windowSize = window;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Cooperates on the first move; thereafter cooperates only if the
	 * opponent did not defect within the recent window.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (window.isEmpty())
			return Answer.Cooperate;
		for (Answer answer : window)
			if (answer == Answer.Defect)
				return Answer.Defect;
		return Answer.Cooperate;
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Slides the window of the opponent's recent moves.
	 * </p>
	 */
	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		window.addLast(lastOpponentsAnswer);
		if (window.size() > windowSize)
			window.removeFirst();
	}

}
