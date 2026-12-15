package de.mhaller.pd;

import java.security.SecureRandom;

public class RandomPrisoner extends AbstractPrisoner{

	private final SecureRandom rnd = new SecureRandom();
	
	@Override
	public Answer choice() {
		return rnd.nextBoolean() ? Answer.Cooperate : Answer.Defect;
	}

}
