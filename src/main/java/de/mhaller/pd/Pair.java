package de.mhaller.pd;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Pair<T> implements Iterable<T> {

	private final T first;
	private final T second;

	public Pair(T first, T second) {
		super();
		this.first = first;
		this.second = second;
	}

	public T getFirst() {
		return first;
	}

	public T getSecond() {
		return second;
	}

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
