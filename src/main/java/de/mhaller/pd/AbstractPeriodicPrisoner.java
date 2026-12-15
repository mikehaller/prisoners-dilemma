package de.mhaller.pd;

import java.util.LinkedList;
import java.util.Queue;

public abstract class AbstractPeriodicPrisoner extends AbstractPrisoner {

	private final Queue<Answer> myFutureAnswers = new LinkedList<Answer>();

	protected abstract void fill(Queue<Answer> answers);

	public AbstractPeriodicPrisoner() {
		super();
	}

	@Override
	public Answer choice() {
		if (myFutureAnswers.isEmpty()) {
			fill(myFutureAnswers);
		}
		return myFutureAnswers.poll();
	}

}