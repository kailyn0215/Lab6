import static org.junit.Assert.*;
import org.junit.Test;

public class TestRemovePositions {
    @Test
    public void testRemovePositionsNormal() {
        ArrayList<Integer> L = new ArrayList<>();
        for (int v : new int[]{3, 10, 8, 5, 12, 67, 25, 22}) {
            L.add(L.size(), v);
        }
        ArrayList<Integer> P = new ArrayList<>();
        int[] positions = {1, 3, 4, 6};
        for (int p : positions) {
            P.add(P.size(), p);
        }
        
        ArrayList.removePositions(L, P);
        
        assertEquals(4, L.size());
        assertEquals(Integer.valueOf(3), L.get(0));
        assertEquals(Integer.valueOf(8), L.get(1));
        assertEquals(Integer.valueOf(67), L.get(2));
        assertEquals(Integer.valueOf(22), L.get(3));
    }

    @Test
    public void testRemovePositionsEmptyList() {
        ArrayList<Integer> L = new ArrayList<>();
        ArrayList<Integer> P = new ArrayList<>();
        ArrayList.removePositions(L, P);
        assertEquals(0, L.size());
    }

    @Test
    public void testRemovePositionsRemoveNone() {
        ArrayList<Integer> L = new ArrayList<>();
        L.add(0, 1);
        L.add(1, 2);
        ArrayList<Integer> P = new ArrayList<>();
        ArrayList.removePositions(L, P);
        assertEquals(2, L.size());
        assertEquals(Integer.valueOf(1), L.get(0));
        assertEquals(Integer.valueOf(2), L.get(1));
    }

    @Test
    public void testRemovePositionsRemoveAll() {
        ArrayList<Integer> L = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            L.add(i, i+1);
        }
        ArrayList<Integer> P = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            P.add(i, i);
        }
        ArrayList.removePositions(L, P);
        assertEquals(0, L.size());
    }

    @Test
    public void testRemovePositionsContiguous() {
        ArrayList<Integer> L = new ArrayList<>();
        for (int v : new int[]{5, 6, 7, 8, 9}) {
            L.add(L.size(), v);
        }
        ArrayList<Integer> P = new ArrayList<>();
        P.add(P.size(), 1);
        P.add(P.size(), 2);
        P.add(P.size(), 3);
        ArrayList.removePositions(L, P);
        assertEquals(2, L.size());
        assertEquals(Integer.valueOf(5), L.get(0));
        assertEquals(Integer.valueOf(9), L.get(1));
    }

    @Test
    public void testRemovePositionsSparse() {
        ArrayList<Integer> L = new ArrayList<>();
        for (int v : new int[]{10, 20, 30, 40, 50, 60, 70}) {
            L.add(L.size(), v);
        }
        ArrayList<Integer> P = new ArrayList<>();
        P.add(P.size(), 0);
        P.add(P.size(), 3);
        P.add(P.size(), 6);
        ArrayList.removePositions(L, P);
        assertEquals(4, L.size());
        assertEquals(Integer.valueOf(20), L.get(0));
        assertEquals(Integer.valueOf(30), L.get(1));
        assertEquals(Integer.valueOf(50), L.get(2));
        assertEquals(Integer.valueOf(60), L.get(3));
    }
}
