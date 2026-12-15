package de.mhaller.pd;

import java.util.Queue;


public class PerKindPrisoner extends AbstractPeriodicPrisoner {

	protected void fill(Queue<Answer> answers) {
		answers.offer(Answer.Defect);
		answers.offer(Answer.Defect);
		answers.offer(Answer.Cooperate);
	}

}
