package de.mhaller.pd;

import java.util.Queue;

/**
 * The mirror image of {@link PerKindPrisoner}: it plays its answers in a
 * fixed period of three, emitting two cooperations followed by one
 * defection (C, C, D, C, C, D, ...).
 *
 * @author Mike Haller
 */
public class PerNastyPrisoner extends AbstractPeriodicPrisoner {

	/**
	 * {@inheritDoc}
	 *
	 * <p>
	 * Offers the period {@code Cooperate, Cooperate, Defect}.
	 * </p>
	 */
	@Override
	protected void fill(Queue<Answer> answers) {
		answers.offer(Answer.Cooperate);
		answers.offer(Answer.Cooperate);
		answers.offer(Answer.Defect);
	}

}
