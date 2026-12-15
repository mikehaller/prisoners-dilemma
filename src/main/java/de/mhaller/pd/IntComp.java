package de.mhaller.pd;

import java.util.Comparator;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

public class IntComp implements Comparator<Entry<?, AtomicInteger>> {

	@Override
	public int compare(Entry<?, AtomicInteger> o1, Entry<?, AtomicInteger> o2) {
		return Integer.valueOf(o1.getValue().intValue()).compareTo(
				Integer.valueOf(o2.getValue().intValue()));
	}
}
