package de.mhaller.pd;

public class Sentence {

	private final int months;

	public Sentence() {
		months = 0;
	}

	public Sentence(Months months) {
		this.months = months.intValue();
	}

	public int months() {
		return months;
	}

}
