package de.mhaller.pd;

import java.util.Queue;


public class PerNastyPrisoner extends AbstractPeriodicPrisoner {

	@Override
	protected void fill(Queue<Answer> answers) {
		answers.offer(Answer.Cooperate);
		answers.offer(Answer.Cooperate);
		answers.offer(Answer.Defect);
	}

}
