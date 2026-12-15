package de.mhaller.pd;

public class AlwaysDefectPrisoner extends AbstractPrisoner {

	@Override
	public Answer choice() {
		return Answer.Defect;
	}

}
