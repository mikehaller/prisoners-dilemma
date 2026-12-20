package de.mhaller.pd;

import java.util.Queue;

/**
 * A prisoner that plays its answers in a fixed period of three, emitting
 * two defections followed by one cooperation (D, D, C, D, D, C, ...).
 *
 * @author Mike Haller
 */
public class PerKindPrisoner extends AbstractPeriodicPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Offers the period {@code Cooperate, Cooperate, Defect}.
	 * </p>
	 */
	protected void fill(Queue<Answer> answers) {
		answers.offer(Answer.Defect);
		answers.offer(Answer.Defect);
		answers.offer(Answer.Cooperate);
	}

}
