package de.mhaller.pd;

public class PavlovPrisoner extends AbstractPrisoner {

	private Answer myLastAnswer;

	@Override
	public Answer choice() {
		Answer answer = calcAnswer();
		myLastAnswer = answer;
		return answer;
	}

	protected Answer calcAnswer() {
		if (getLastOpponentsAnswer() == Answer.None) {
			return Answer.Cooperate;
		}
		if (getLastOpponentsAnswer() != myLastAnswer) {
			return Answer.Defect;
		}
		if (getLastOpponentsAnswer() == myLastAnswer) {
			return Answer.Cooperate;
		}
		throw new IllegalStateException();
	}

}
