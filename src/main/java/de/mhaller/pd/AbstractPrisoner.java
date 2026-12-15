package de.mhaller.pd;

public abstract class AbstractPrisoner implements Prisoner {

	private Answer lastOpponentsAnswer = Answer.None;

	@Override
	public void tellOpponentsResult(Answer lastOpponentsAnswer) {
		this.lastOpponentsAnswer = lastOpponentsAnswer;
	}
	
	public Answer getLastOpponentsAnswer() {
		return lastOpponentsAnswer;
	}

}
