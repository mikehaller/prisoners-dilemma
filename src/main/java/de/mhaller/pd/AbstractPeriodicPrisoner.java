package de.mhaller.pd;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Base class for prisoners that play a fixed, repeating cycle of answers.
 *
 * <p>
 * Subclasses define one period of the cycle by offering answers to the
 * queue handed to {@link #fill(Queue)}. Whenever the queue is exhausted,
 * the cycle is refilled and the next answer is polled.
 * </p>
 *
 * @author Mike Haller
 */
public abstract class AbstractPeriodicPrisoner extends AbstractPrisoner {

	private final Queue<Answer> myFutureAnswers = new LinkedList<Answer>();

	/**
	 * Fills the given queue with one full period of this prisoner's answer
	 * cycle. Called whenever the queue has been exhausted.
	 *
	 * @param answers
	 *            the queue to offer the period's answers to
	 */
	protected abstract void fill(Queue<Answer> answers);

	/**
	 * Creates a prisoner with an empty answer cycle; subclasses provide
	 * the period of the cycle via {@link #fill(Queue)} on first use.
	 */
	public AbstractPeriodicPrisoner() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Returns the next answer of the periodic cycle, refilling the cycle
	 * on demand.
	 * </p>
	 */
	@Override
	public Answer choice() {
		if (myFutureAnswers.isEmpty()) {
			fill(myFutureAnswers);
		}
		return myFutureAnswers.poll();
	}

}
