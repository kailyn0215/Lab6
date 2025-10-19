import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Realization of a list by means of a dynamic array.
 * This is a simplified version of the java.util.ArrayList class.
 *
 * @param <E> ArrayList can store any generic types.
 */
public class ArrayList<E> implements List<E> {

    // instance variables

    /** Default array capacity. */
    public static final int CAPACITY = 16; // default array capacity

    /** Generic array used for storage of list elements. */
    private E[] data; // generic array used for storage

    /** Current number of elements in the list. */
    private int size = 0; // current number of elements

    // constructors

    /** Creates an array list with default initial capacity. */
    public ArrayList() {
        this(CAPACITY);
    }

    /**
     * Creates an array list with given initial capacity.
     * @param capacity the maximum number of elements the array can store.
     */
    @SuppressWarnings({"unchecked"})
    public ArrayList(int capacity) {
        // safe cast; compiler may give warning
        data = (E[]) new Object[capacity];
    }

    // public methods

    /**
     * Returns the number of elements in the list.
     * @return number of elements in the list.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Tests whether the array list is empty.
     * @return true if the array list is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns (but does not remove) the element at index i.
     * @param i the index of the element to return.
     * @return the element at the specified index.
     * @throws IndexOutOfBoundsException if index is out of range.
     */
    @Override
    public E get(int i) throws IndexOutOfBoundsException {
        checkIndex(i, size);
        return data[i];
    }

    /**
     * Replaces the element at the specified index with the given element,
     * returning the element previously stored.
     * @param i the index of the element to replace.
     * @param e the new element to be stored.
     * @return the previously stored element.
     * @throws IndexOutOfBoundsException if index is out of range.
     */
    @Override
    public E set(int i, E e) throws IndexOutOfBoundsException {
        checkIndex(i, size);
        E temp = data[i];
        data[i] = e;
        return temp;
    }

    /**
     * Inserts the given element at the specified index of the list,
     * shifting all subsequent elements one position further.
     * @param i the index at which the new element should be stored.
     * @param e the new element to be stored.
     * @throws IndexOutOfBoundsException if index is out of range.
     */
    @Override
    public void add(int i, E e) throws IndexOutOfBoundsException {
        checkIndex(i, size + 1);
        if (size == data.length) { // not enough capacity
            resize(2 * data.length); // double capacity
        }
        for (int k = size - 1; k >= i; k--) { // shift rightmost elements
            data[k + 1] = data[k];
        }
        data[i] = e; // ready to place new element
        size++;
    }

    /**
     * Removes and returns the element at given index,
     * shifting subsequent elements one position closer to front.
     * @param i the index of element to remove.
     * @return the element previously stored at index i.
     * @throws IndexOutOfBoundsException if index out of range.
     */
    @Override
    public E remove(int i) throws IndexOutOfBoundsException {
        checkIndex(i, size);
        E temp = data[i];
        for (int k = i; k < size - 1; k++) { // shift elements left to fill hole
            data[k] = data[k + 1];
        }
        data[size - 1] = null; // help garbage collection
        size--;
        return temp;
    }

    // utility methods

    /**
     * Checks whether the given index is in range [0, n-1].
     * @param i index to check.
     * @param n upper bound (exclusive).
     * @throws IndexOutOfBoundsException if index out of range.
     */
    protected void checkIndex(int i, int n) throws IndexOutOfBoundsException {
        if (i < 0 || i >= n) {
            throw new IndexOutOfBoundsException("Illegal index: " + i);
        }
    }

    /**
     * Resizes internal array to have given capacity >= size.
     * @param capacity new capacity.
     */
    @SuppressWarnings({"unchecked"})
    protected void resize(int capacity) {
        E[] temp = (E[]) new Object[capacity];
        for (int k = 0; k < size; k++) {
            temp[k] = data[k];
        }
        data = temp;
    }

    //------------------- nested ArrayIterator class -------------------

    /**
     * Inner class implementing simple forward iterator over ArrayList.
     */
    private class ArrayIterator implements Iterator<E> {
        private int j = 0;          // index of next element
        private boolean removable = false;  // can remove be called?

        @Override
        public boolean hasNext() {
            return j < size;
        }

        @Override
        public E next() {
            if (j == size) {
                throw new NoSuchElementException("No next element");
            }
            removable = true;
            return data[j++];
        }

        @Override
        public void remove() {
            if (!removable) {
                throw new IllegalStateException("Nothing to remove");
            }
            ArrayList.this.remove(j - 1);
            j--;
            removable = false;
        }
    }

    /**
     * Returns simple iterator over elements in list.
     * @return an Iterator over elements.
     */
    @Override
    public Iterator<E> iterator() {
        return new ArrayIterator();
    }

    public class MyListIterator implements MyIterator<E> {
        private int cursor;       // index of next element to return
        private int lastRet = -1; // index of last element returned; -1 if none
        private boolean removable = false; // flag for remove/set validity

        public MyListIterator() {
            this.cursor = 0;
        }

        public MyListIterator(int index) {
            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException("Index: " + index);
            }
            this.cursor = index;
        }

        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastRet = cursor;
            removable = true;
            return data[cursor++];
        }

        @Override
        public boolean hasPrevious() {
            return cursor > 0;
        }

        @Override
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            cursor--;
            lastRet = cursor;
            removable = true;
            return data[cursor];
        }

        @Override
        public void remove() {
            if (!removable) {
                throw new IllegalStateException("Illegal state for remove");
            }
            ArrayList.this.remove(lastRet);
            if (lastRet < cursor) {
                cursor--;
            }
            lastRet = -1;
            removable = false;
        }

        @Override
        public void set(E e) {
            if (!removable) {
                throw new IllegalStateException("Illegal state for set");
            }
            data[lastRet] = e;
        }
    }

    public MyIterator<E> myListIterator() {
        return new MyListIterator();
    }

    public MyIterator<E> myListIterator(int i) {
        return new MyListIterator(i);
    }

    /**
     * Removes elements from ArrayList L at the positions specified in ArrayList P.
     * Positions in P must be valid indices of L, sorted ascending.
     * Uses MyListIterator to avoid index shifting problems.
     * @param <E> element type.
     * @param L the list from which to remove elements.
     * @param P the positions of elements to remove.
     */
    public static <E> void removePositions(ArrayList<E> L, ArrayList<Integer> P) {
        MyIterator<Integer> posIter = P.myListIterator();
        MyIterator<E> listIter = L.myListIterator();

        int currentPos = 0;
        int targetPos = posIter.hasNext() ? posIter.next() : -1;

        while (listIter.hasNext()) {
            listIter.next();
            if (currentPos == targetPos) {
                listIter.remove();
                targetPos = posIter.hasNext() ? posIter.next() : -1;
            }
            currentPos++;
        }
    }

}
