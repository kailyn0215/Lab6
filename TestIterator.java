import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class TestIterator {
    private ArrayList<Integer> list;
    private Iterator<Integer> itr;

    @Before
    public void setUp() {
        list = new ArrayList<>();
        list.add(0, 10);
        list.add(1, 20);
        list.add(2, 30);
        itr = list.iterator();
    }

    @Test
    public void testHasNextAndNext() {
        assertTrue(itr.hasNext());
        assertEquals(Integer.valueOf(10), itr.next());
        assertTrue(itr.hasNext());
        assertEquals(Integer.valueOf(20), itr.next());
        assertTrue(itr.hasNext());
        assertEquals(Integer.valueOf(30), itr.next());
        assertFalse(itr.hasNext());
    }

    @Test(expected = NoSuchElementException.class)
    public void testNextThrowsException() {
        itr.next();
        itr.next();
        itr.next();
        itr.next(); // throw exception here
    }

    @Test
    public void testRemove() {
        itr.next();
        itr.remove();
        assertEquals(2, list.size());
        assertEquals(Integer.valueOf(20), list.get(0));

        itr.next();
        itr.remove();
        assertEquals(1, list.size());
        assertEquals(Integer.valueOf(30), list.get(0));
    }


    @Test(expected = IllegalStateException.class)
    public void testRemoveIllegalState() {
        itr.remove(); // remove called before next()
    }
}
