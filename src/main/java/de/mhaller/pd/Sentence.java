package de.mhaller.pd;

/**
 * A jail sentence expressed in months.
 *
 * <p>
 * Sentences compare by value: two sentences are equal if and only if they
 * denote the same number of months. A sentence created with the no-arg
 * constructor denotes zero months (the prisoner goes free).
 * </p>
 *
 * @author Mike Haller
 */
public class Sentence {

	private final int months;

	/**
	 * Creates a sentence of zero months, i.e. the prisoner goes free.
	 */
	public Sentence() {
		months = 0;
	}

	/**
	 * @param months
	 *            the length of the sentence
	 */
	public Sentence(Months months) {
		this.months = months.intValue();
	}

	/**
	 * Returns the length of this sentence.
	 *
	 * @return the number of months of this sentence
	 */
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
