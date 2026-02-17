package myAdapter;

import java.util.NoSuchElementException;

/**
 * An iterator over a collection.
 * * @see HCollection
 */
public interface HIterator {
    /**
     * Returns true if the iteration has more elements.
     * @return true if the iteration has more elements.
     */
    boolean hasNext();

    /**
     * Returns the next element in the iteration.
     * @return the next element in the iteration.
     * @throws NoSuchElementException iteration has no more elements.
     */
    Object next();

    /**
     * Removes from the underlying collection the last element returned by the iterator.
     * This method can be called only once per call to next.
     * @throws UnsupportedOperationException if the remove operation is not supported.
     * @throws IllegalStateException if the next method has not yet been called, or the remove method has already been called after the last call to the next method.
     */
    void remove();
}