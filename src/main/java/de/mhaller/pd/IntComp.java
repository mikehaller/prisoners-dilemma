package de.mhaller.pd;

import java.util.Comparator;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Comparator that orders map entries by their {@link AtomicInteger} value,
 * used to sort the benchmark results by accumulated months.
 *
 * @author Mike Haller
 */
public class IntComp implements Comparator<Entry<?, AtomicInteger>> {

	/**
	 * Compares two entries by the integer value they hold.
	 *
	 * @param o1
	 *            the first entry
	 * @param o2
	 *            the second entry
	 * @return a negative integer, zero or a positive integer as the first
	 *         entry's value is less than, equal to or greater than the
	 *         second entry's value
	 */
	@Override
	public int compare(Entry<?, AtomicInteger> o1, Entry<?, AtomicInteger> o2) {
		return Integer.valueOf(o1.getValue().intValue()).compareTo(
				Integer.valueOf(o2.getValue().intValue()));
	}
}
