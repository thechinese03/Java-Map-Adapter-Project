package myAdapter;



/**
 * MapEntry implements the HMap.HEntry interface.
 * It represents a key-value pair in the map. This implementation is "backed" by the map,
 * meaning changes to the entry (via setValue) or changes to the map reflect in each other.
 */
public class MapEntry implements HMap.HEntry {
    private Object key;
    private MapAdapter parent;


    /**
     * Constructs a new MapEntry.
     * @param k the key represented by this entry.
     * @param v the value represented by this entry (not stored directly to ensure backing).
     * @param p the parent MapAdapter to which this entry belongs.
     */
    public MapEntry(Object k, Object v, MapAdapter p) {
        this.key = k;
        this.parent = p;
    }

    /**
     * Returns the key corresponding to this entry.
     * @return the key corresponding to this entry.
     */
    public Object getKey() { return key; }

    /**
     * Returns the value corresponding to this entry.
     * @return the value corresponding to this entry, retrieved from the parent map.
     */
    public Object getValue() { 
        return parent.get(key);
    }

    /**
     * Replaces the value corresponding to this entry with the specified value.
     * @param v new value to be stored in this entry.
     * @return old value corresponding to the entry.
     * @throws NullPointerException if the specified value is null.
     */
    public Object setValue(Object v) {
        return parent.put(key, v);
        
    }

    /**
     * Compares the specified object with this entry for equality.
     * @param o object to be compared for equality with this map entry.
     * @return true if the specified object is equal to this map entry.
     */
    public boolean equals(Object o) {
        if (!(o instanceof HMap.HEntry)) return false;
        HMap.HEntry e = (HMap.HEntry) o;
        Object v1 = getValue();
        Object v2 = e.getValue();
        return (key.equals(e.getKey()) && (v1 == null ? v2 == null : v1.equals(v2)));
    }

    /**
     * Returns the hash code value for this map entry.
     * The hash code is defined as (key==null ? 0 : key.hashCode()) ^ (value==null ? 0 : value.hashCode()).
     * @return the hash code value for this map entry.
     */
    public int hashCode() {
        Object v = getValue();
        return (key.hashCode() ^ (v == null ? 0 : v.hashCode()));
    }



}