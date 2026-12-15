package de.mhaller.pd;

import static org.junit.Assert.*;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.Test;

public class PairTest {

	@Test
	public void testIterable() throws Exception {
		Object o1 = new Object();
		Object o2 = new Object();
		Pair<Object> pair = new Pair<Object>(o1, o2);
		Iterator<Object> iterator = pair.iterator();
		assertTrue(iterator.hasNext());
		assertSame(o1, iterator.next());
		assertTrue(iterator.hasNext());
		assertSame(o2, iterator.next());
		assertFalse(iterator.hasNext());
		try {
			iterator.next();
			fail("NoSuchElementException expected");
		} catch (NoSuchElementException expected) {

		}
	}

}
