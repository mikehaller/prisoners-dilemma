package de.mhaller.pd;

public class AlwaysCooperatePrisoner extends AbstractPrisoner {

	@Override
	public Answer choice() {
		return Answer.Cooperate;
	}

}
