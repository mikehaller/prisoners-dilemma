package de.mhaller.pd;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.Test;

/**
 * Tests for {@link Pair}, especially its iteration contract.
 *
 * @author Mike Haller
 */
public class PairTest {

	/**
	 * Verifies that the iterator yields the elements in insertion order
	 * exactly once and then throws {@link NoSuchElementException}.
	 *
	 * @throws Exception
	 *             unexpected
	 */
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
