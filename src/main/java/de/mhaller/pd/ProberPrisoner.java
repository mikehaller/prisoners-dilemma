package de.mhaller.pd;

import java.util.Stack;

public class ProberPrisoner extends AbstractPrisoner {

	private final Stack<Answer> myFutureAnswers = new Stack<Answer>();
	
	private final Stack<Answer> opponentAnswers = new Stack<Answer>();

	private final TitForTatPrisoner tft = new TitForTatPrisoner();

	public ProberPrisoner() {
		myFutureAnswers.push(Answer.Cooperate);
		myFutureAnswers.push(Answer.Defect);
		myFutureAnswers.push(Answer.Defect);
	}

	@Override
	public Answer choice() {
		if (!myFutureAnswers.isEmpty())
			return myFutureAnswers.pop();

		if (opponentAnswers.get(1) == Answer.Cooperate
				&& opponentAnswers.get(2) == Answer.Cooperate) {
			return Answer.Defect;
		}
		
		return tft.choice();
	}

	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		super.tellOpponentsResult(lastOpponentsAnswer);
		tft.tellOpponentsResult(lastOpponentsAnswer);
		opponentAnswers.push(lastOpponentsAnswer);
	}

}
