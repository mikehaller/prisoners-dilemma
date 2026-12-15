package de.mhaller.pd;

public class SpitePrisoner extends AbstractPrisoner {

	private boolean betrayed = false;

	@Override
	public Answer choice() {
		if (getLastOpponentsAnswer() == Answer.Defect)
			betrayed = true;
		if (betrayed)
			return Answer.Defect;
		return Answer.Cooperate;
	}

}
