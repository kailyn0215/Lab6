import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.NoSuchElementException;

public class TestMyListIterator {
    ArrayList<String> list = new ArrayList<>();
    MyIterator<String> itr = list.myListIterator();


    @Before
    public void setUp() {
        list = new ArrayList<>();
        list.add(0, "a");
        list.add(1, "b");
        list.add(2, "c");
        itr = list.myListIterator();
    }

    @Test
    public void testHasNextAndNext() {
        assertTrue(itr.hasNext());
        assertEquals("a", itr.next());
        assertTrue(itr.hasNext());
        assertEquals("b", itr.next());
        assertTrue(itr.hasNext());
        assertEquals("c", itr.next());
        assertFalse(itr.hasNext());
    }

    @Test(expected = NoSuchElementException.class)
    public void testNextThrowsException() {
        itr.next();
        itr.next();
        itr.next();
        itr.next(); // should throw NoSuchElementException
    }

    @Test
    public void testHasPreviousAndPrevious() {
        // Move to end first
        while (itr.hasNext()) {
            itr.next();
        }
        assertTrue(itr.hasPrevious());
        assertEquals("c", itr.previous());
        assertTrue(itr.hasPrevious());
        assertEquals("b", itr.previous());
        assertTrue(itr.hasPrevious());
        assertEquals("a", itr.previous());
        assertFalse(itr.hasPrevious());
    }

    @Test(expected = NoSuchElementException.class)
    public void testPreviousThrowsException() {
        itr.previous(); // before first element - should throw exception
    }

    @Test
    public void testRemove() {
        itr.next();  // "a"
        itr.remove();
        assertEquals(2, list.size());
        assertEquals("b", list.get(0));

        itr.next();  // "b"
        itr.next();  // "c"
        itr.remove();
        assertEquals(1, list.size());
        assertEquals("b", list.get(0));
    }

    @Test(expected = IllegalStateException.class)
    public void testRemoveIllegalState() {
        itr.remove(); // remove called before next or previous
    }

    @Test
    public void testSet() {
        itr.next();  // "a"
        itr.set("alpha");
        assertEquals("alpha", list.get(0));

        itr.next();  // "b"
        itr.remove();

        itr.next();  // now at "c"
        itr.set("gamma");
        assertEquals("gamma", list.get(1));
    }

    @Test(expected = IllegalStateException.class)
    public void testSetIllegalState() {
        itr.set("fail"); // set before next or previous
    }

    @Test
    public void testMyListIteratorAtIndex() {
        itr = list.myListIterator(2);
        assertTrue(itr.hasPrevious());
        assertFalse(itr.hasNext()); // at position before index 2, so only previous
        assertEquals("b", itr.previous());
    }
}
