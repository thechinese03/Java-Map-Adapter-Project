package myAdapter;


/**
 * The root interface in the collection hierarchy. A collection represents a group of objects, 
 * known as its elements. This interface is compliant with J2SE 1.4.2.
 */
public interface HCollection {
    /** @return the number of elements in this collection. */
    int size();
    /** @return true if this collection contains no elements. */
    boolean isEmpty();
    /** 
     * @param o element whose presence in this collection is to be tested. 
     * @return true if contains. 
     * */
    boolean contains(Object o);
    /** @return an iterator over the elements in this collection. */
    HIterator iterator();
    /** @return an array containing all of the elements in this collection. */
    Object[] toArray();
    /** 
     * @param a the array into which the elements are to be stored. 
     * @return the array. 
     * */
    Object[] toArray(Object[] a);
    /** @throws UnsupportedOperationException if not supported. */
    boolean add(Object o);
    /** 
     * @param o element to be removed. 
     * @return true if removed. 
     * */
    boolean remove(Object o);
    /** 
     * @param c collection to be checked. 
     * @return true if all contained. 
     * */
    boolean containsAll(HCollection c);
    /** @throws UnsupportedOperationException if not supported. */
    boolean addAll(HCollection c);
    /** 
     * @param c elements to be removed. 
     * @return true if changed. 
     * */
    boolean removeAll(HCollection c);
    /** 
     * @param c elements to be retained. 
     * @return true if changed. 
     * */
    boolean retainAll(HCollection c);
    /** Removes all of the elements from this collection. */
    void clear();
    /** 
     * @param o object to be compared. 
     * @return true if equal. 
     * */
    boolean equals(Object o);
    /** @return the hash code value for this collection. */
    int hashCode();
    
}