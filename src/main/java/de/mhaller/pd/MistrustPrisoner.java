package de.mhaller.pd;

public class MistrustPrisoner extends AbstractPrisoner {

	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.None)
			return Answer.Defect;
		return getLastOpponentsAnswer();
	}

}
