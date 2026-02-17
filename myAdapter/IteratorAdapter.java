package myAdapter;

import java.util.Enumeration;
import java.util.NoSuchElementException;



/**
 * IteratorAdapter adapts the Enumeration of CLDC 1.1 to the HIterator interface.
 * It supports iteration over keys, values, and entries based on the 'type' parameter.
 * This iterator is backed by the MapAdapter, allowing element removal during iteration.
 */
public class IteratorAdapter implements HIterator {
    private Enumeration enumeration;
    private MapAdapter map;
    private Object lastRet;
    private int type;
    private boolean canRemove;
    

    /**
     * Constructs a new IteratorAdapter.
     * @param en the underlying enumeration from the Hashtable.
     * @param m the MapAdapter this iterator is operating on.
     * @param t the type of iteration: 0 for keys, 1 for values, 2 for entries.
     */
    public IteratorAdapter(Enumeration en, MapAdapter m, int t) {
        this.enumeration = en;
        this.map = m;
        this.type = t;
        this.lastRet = null;
        this.canRemove = false;
    }

    /**
     * Returns true if the iteration has more elements.
     * @return true if the iteration has more elements.
     */
    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    /**
     * Returns the next element in the iteration.
     * @return the next element in the iteration.
     * @throws NoSuchElementException if the iteration has no more elements.
     */
    public Object next() {
        if (!hasNext()) throw new NoSuchElementException();
        lastRet = enumeration.nextElement();
        canRemove = true;
        return lastRet;
    }


    /**
     * Removes from the underlying collection the last element returned by the iterator.
     * This method can be called only once per call to next().
     * @throws IllegalStateException if the next method has not yet been called, 
     * or the remove method has already been called after the last call to the next method.
     */
    public void remove() {
        if (!canRemove) throw new IllegalStateException();
        
        Object keyToRemove = null;
        if (type == 0) {
            keyToRemove = lastRet;
        } else if (type == 1) {
            HIterator it = map.keySet().iterator();
            while (it.hasNext()) {
                Object k = it.next();
                if (map.get(k).equals(lastRet)) {
                    keyToRemove = k;
                    break;
                }
            }
        } else if (type == 2) {
            keyToRemove = ((HMap.HEntry) lastRet).getKey();
        }

        if (keyToRemove != null) {
            map.remove(keyToRemove);
        }
        canRemove = false;
    }
}