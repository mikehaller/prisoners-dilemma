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



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Sentence))
			return false;
		return months == ((Sentence) obj).months;
	}

	@Override
	public int hashCode() {
		return Integer.valueOf(months).hashCode();
	}
}
