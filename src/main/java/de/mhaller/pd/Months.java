package de.mhaller.pd;

/**
 * A non-negative duration in months, used to express jail sentences.
 *
 * <p>
 * This is a plain value type without validation: negative values are
 * accepted, since the original game rules never produce them.
 * </p>
 *
 * @author Mike Haller
 */
public class Months {

	private int months;

	/**
	 * @param months
	 *            the duration in months
	 */
	public Months(int months) {
		this.months = months;
	}

	/**
	 * Returns the duration as a plain {@code int}.
	 *
	 * @return the number of months
	 */
	int intValue() {
		return months;
	}

}
