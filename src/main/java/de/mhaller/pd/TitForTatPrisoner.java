package de.mhaller.pd;

public class TitForTatPrisoner extends AbstractPrisoner {

	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Cooperate;
		return getLastOpponentsAnswer();
	}

}
