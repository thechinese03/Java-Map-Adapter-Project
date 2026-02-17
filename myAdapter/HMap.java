package myAdapter;



/**
 * An object that maps keys to values. A map cannot contain duplicate keys; 
 * each key can map to at most one value.
 */
public interface HMap {
    /** @return the number of key-value mappings. */
    int size();
    /** @return true if empty. */
    boolean isEmpty();
    /** 
     * @param key key to check. 
     * @return true if contains. 
     * */
    boolean containsKey(Object key);
    /** 
     * @param value value to check. 
     * @return true if contains.  
    */
    boolean containsValue(Object value);
    /** 
     * @param key key to return value for. 
     * @return the value or null. 
     * */
    Object get(Object key);
    /** 
     * @param key key to insert. 
     * @param value value to insert. 
     * @return old value or null. 
     * */
    Object put(Object key, Object value);
    /** 
     * @param key key to remove. 
     * @return old value or null. 
     * */
    Object remove(Object key);
    /** @param t mappings to store. */
    void putAll(HMap t);
    /** Removes all mappings. */
    void clear();
    /** @return a set view of the keys. */
    HSet keySet();
    /** @return a collection view of the values. */
    HCollection values();
    /** @return a set view of the mappings. */
    HSet entrySet();
    /** @param o object to compare. @return true if equal. */
    boolean equals(Object o);
    /** @return hash code for the map. */
    int hashCode();


    /** A map entry (key-value pair). */
    interface HEntry {
        Object getKey();
        Object getValue();
        Object setValue(Object value);
        boolean equals(Object o);
        int hashCode();
    }
    
}