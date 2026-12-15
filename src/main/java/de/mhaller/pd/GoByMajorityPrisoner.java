package de.mhaller.pd;

public class GoByMajorityPrisoner extends AbstractPrisoner {

	private int[] count = new int[Answer.values().length];

	@Override
	public Answer choice() {
		record(getLastOpponentsAnswer());
		return calcAnswer();
	}

	private Answer calcAnswer() {
		if (count[Answer.Cooperate.ordinal()] > count[Answer.Defect.ordinal()]) {
			return Answer.Cooperate;
		}
		if (count[Answer.Cooperate.ordinal()] < count[Answer.Defect.ordinal()]) {
			return Answer.Defect;
		}
		return Answer.Cooperate;
	}

	private void record(Answer answer) {
		count[answer.ordinal()]++;
	}

}
