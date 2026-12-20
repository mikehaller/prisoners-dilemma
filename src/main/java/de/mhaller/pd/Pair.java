package de.mhaller.pd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A pair of two elements. Immutable and iterable in insertion order
 * (first, then second).
 *
 * <p>
 * Used to represent the two prisoners of a game; the iteration order is
 * significant because {@code first} is the perspective the benchmark
 * accumulates results for.
 * </p>
 *
 * @param <T>
 *            the element type
 * @author Mike Haller
 */
public class Pair<T> implements Iterable<T> {

	private final T first;
	private final T second;

	/**
	 * @param first
	 *            the first element
	 * @param second
	 *            the second element
	 */
	public Pair(T first, T second) {
		super();
		this.first = first;
		this.second = second;
	}

	/**
	 * @return the first element
	 */
	public T getFirst() {
		return first;
	}

	/**
	 * @return the second element
	 */
	public T getSecond() {
		return second;
	}

	/**
	 * Returns an iterator over the pair in insertion order.
	 *
	 * @return an iterator yielding {@link #getFirst() first} followed by
	 *         {@link #getSecond() second}
	 */
	@Override
	public Iterator<T> iterator() {
		return new Iterator<T>() {
			private T current = null;

			@Override
			public boolean hasNext() {
				return current != second;
			}

			@Override
			public T next() {
				if (!hasNext())
					throw new NoSuchElementException();
				return current == null ? (current = first) : (current = second);
			}

			@Override
			public void remove() {
				throw new UnsupportedOperationException();
			}
		};
	}

}
