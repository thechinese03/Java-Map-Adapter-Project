
package myAdapter;

import java.util.Hashtable;
import java.util.Enumeration;
import java.util.Vector;



/**
 * MapAdapter implements the HMap interface by adapting a CLDC 1.1 Hashtable.
 * This implementation is designed to be compliant with the J2SE 1.4.2 Map specification
 * while respecting the constraints of the CLDC 1.1 environment.
 */
public class MapAdapter implements HMap {
    private Hashtable table;

    /**
     * Constructs a new, empty map.
     */
    public MapAdapter() {
        table = new Hashtable();
    }


    /**
     * Constructs a new map with the same mappings as the given map.
     * @param m the map whose mappings are to be placed in this map.
     * @throws NullPointerException if the specified map is null.
     */
    public MapAdapter(HMap m) {
        this();
        putAll(m);
    }


    /**
     * Returns the number of key-value mappings in this map.
     * @return the number of key-value mappings in this map.
     */
    public int size() {
        return table.size();
    }


    /**
     * Returns true if this map contains no key-value mappings.
     * @return true if this map contains no key-value mappings.
     */
    public boolean isEmpty() {
        return table.isEmpty();
    }


    /**
     * Returns true if this map contains a mapping for the specified key.
     * @param key key whose presence in this map is to be tested.
     * @return true if this map contains a mapping for the specified key.
     * @throws NullPointerException if the specified key is null.
     */
    public boolean containsKey(Object key) {
        return table.containsKey(key);
    }


    /**
     * Returns true if this map maps one or more keys to the specified value.
     * @param value value whose presence in this map is to be tested.
     * @return true if this map maps one or more keys to the specified value.
     * @throws NullPointerException if the specified value is null.
     */
    public boolean containsValue(Object value) {
        return table.contains(value);
    }


    /**
     * Returns the value to which this map maps the specified key.
     * @param key key whose associated value is to be returned.
     * @return the value to which this map maps the specified key, or null if no mapping exists.
     * @throws NullPointerException if the specified key is null.
     */
    public Object get(Object key) {
        return table.get(key);
    }


    /**
     * Associates the specified value with the specified key in this map.
     * @param key key with which the specified value is to be associated.
     * @param value value to be associated with the specified key.
     * @return previous value associated with specified key, or null if there was no mapping.
     * @throws NullPointerException if the specified key or value is null.
     */
    public Object put(Object key, Object value) {
        if (key == null || value == null) {
            throw new NullPointerException("Key or value cannot be null");
        }
        return table.put(key, value);
    }


    /**
     * Removes the mapping for this key from this map if it is present.
     * @param key key whose mapping is to be removed from the map.
     * @return previous value associated with specified key, or null if there was no mapping.
     * @throws NullPointerException if the specified key is null.
     */
    public Object remove(Object key) {
        return table.remove(key);
    }


    /**
     * Removes all mappings from this map.
     */
    public void clear() {
        table.clear();
    }


    /**
     * Copies all of the mappings from the specified map to this map.
     * @param t Mappings to be stored in this map.
     * @throws NullPointerException if the specified map is null.
     */
    public void putAll(HMap t) {
        if (t == null) throw new NullPointerException("Specified map is null");
        HIterator it = t.entrySet().iterator();
        while (it.hasNext()) {
            HMap.HEntry entry = (HMap.HEntry) it.next();
            this.put(entry.getKey(), entry.getValue());
        }
    }


    /**
     * Returns a set view of the keys contained in this map.
     * @return a set view of the keys contained in this map.
     */
    public HSet keySet() {
        return new KeySet();
    }


    /**
     * Returns a collection view of the values contained in this map.
     * @return a collection view of the values contained in this map.
     */
    public HCollection values() {
        return new ValuesCollection();
    }


    /**
     * Returns a set view of the mappings contained in this map.
     * @return a set view of the mappings contained in this map.
     */
    public HSet entrySet() {
        return new EntrySet();
    }

    
    /**
     * Inner class representing the set view of the keys contained in the map.
     */
    private class KeySet implements HSet {
        /**
         * Returns the number of elements in this set.
         * @return the number of elements in this set.
         */
        public int size() { return MapAdapter.this.size(); }
        /**
         * Returns true if the map is empty.
         * @return true if this set contains no elements.
         */
        public boolean isEmpty() { return MapAdapter.this.isEmpty(); }
        /**
         * Removes all keys from the map.
         */
        public void clear() { MapAdapter.this.clear(); }
        /**
         * Returns true if this set contains the specified element.
         * @param o element whose presence in this set is to be tested.
         * @return true if this set contains the specified element.
         */
        public boolean contains(Object o) { return MapAdapter.this.containsKey(o); }
        /**
         * Returns an iterator over the elements in this set.
         * @return an HIterator over the elements in this set.
         */
        public HIterator iterator() {
            return new IteratorAdapter(table.keys(), MapAdapter.this, 0);
        }
        /**
         * Removes the specified element from this set if it is present.
         * @param o object to be removed from this set, if present.
         * @return true if the set contained the specified element.
         */
        public boolean remove(Object o) {
            if (contains(o)) {
                MapAdapter.this.remove(o);
                return true;
            }
            return false;
        }
        /**
         * Not supported in KeySet.
         * @throws UnsupportedOperationException always.
         */
        public boolean add(Object o) { throw new UnsupportedOperationException(); }
        /**
         * Not supported in KeySet.
         * @throws UnsupportedOperationException always.
         */
        public boolean addAll(HCollection c) { throw new UnsupportedOperationException(); }
        
        /**
         * Returns an array containing all of the keys in this set.
         * @return an array containing all of the elements in this set.
         */
        public Object[] toArray() {
            Object[] res = new Object[size()];
            HIterator it = iterator();
            for (int i = 0; it.hasNext(); i++) res[i] = it.next();
            return res;
        }

        /**
         * Returns an array containing all of the keys in this set.
         * @param a the array into which the elements are to be stored.
         * @return an array containing the elements of this set.
         * @throws NullPointerException if the specified array is null.
         */
        public Object[] toArray(Object[] a) {
            int s = size();
            if (a.length < s) a = (Object[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), s);
            HIterator it = iterator();
            for (int i = 0; i < s; i++) a[i] = it.next();
            if (a.length > s) a[s] = null;
            return a;
        }

        /**
         * Returns true if this set contains all of the elements of the specified collection.
         * @param c collection to be checked for containment in this set.
         * @return true if this set contains all of the elements of the specified collection.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean containsAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            HIterator it = c.iterator();
            while (it.hasNext()) {
                if (!this.contains(it.next())) return false;
            }
            return true;
        }


        /**
         * Removes from this set all of its elements that are contained in the specified collection.
         * @param c collection that defines which elements will be removed from this set.
         * @return true if this set changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean removeAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean modified = false;
            HIterator it = c.iterator();
            while (it.hasNext()) {
                if (this.remove(it.next())) modified = true;
            }
            return modified;
        }


        /**
         * Retains only the elements in this set that are contained in the specified collection.
         * @param c collection that defines which elements this set will retain.
         * @return true if this set changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean retainAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean modified = false;
            HIterator it = this.iterator();
            while (it.hasNext()) {
                if (!c.contains(it.next())) {
                    it.remove();
                    modified = true;
                }
            }
            return modified;
        }

        
    }


    /**
     * Inner class representing the collection view of the values contained in the map.
     */
    private class ValuesCollection implements HCollection {
        /** 
         * @return the number of values in this map. 
         * */
        public int size() { return MapAdapter.this.size(); }
        /** 
         * @return true if the map contains no mappings. 
         * */
        public boolean isEmpty() { return MapAdapter.this.isEmpty(); }
        /** 
         * Removes all mappings from the map. 
        */
        public void clear() { MapAdapter.this.clear(); }
        /**
         * Returns true if this collection contains the specified element.
         * @param o element whose presence in this collection is to be tested.
         * @return true if this collection contains the specified element.
         */
        public boolean contains(Object o) { return MapAdapter.this.containsValue(o); }
        /**
         * Returns an iterator over the values in this collection.
         * @return an HIterator over the values in this collection.
         */
        public HIterator iterator() {
            return new IteratorAdapter(table.elements(), MapAdapter.this, 1);
        }
        /**
         * Not supported in ValuesCollection.
         * @param o element to be added.
         * @return never returns.
         * @throws UnsupportedOperationException always.
         */
        public boolean add(Object o) { throw new UnsupportedOperationException(); }
        /**
         * Not supported in ValuesCollection.
         * @param c collection containing elements to be added.
         * @return never returns.
         * @throws UnsupportedOperationException always.
         */
        public boolean addAll(HCollection c) { throw new UnsupportedOperationException(); }
        /**
         * Removes a single instance of the specified element from this collection.
         * @param o element to be removed from this collection, if present.
         * @return true if the collection contained the specified element.
         * @throws NullPointerException if the specified element is null.
         */
        public boolean remove(Object o) {
            if (o == null) throw new NullPointerException();
            HIterator it = iterator();
            while (it.hasNext()) {
                if (it.next().equals(o)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        /**
         * Returns an array containing all of the values in this collection.
         * @return an array containing all of the elements in this collection.
         */
        public Object[] toArray() {
            Object[] res = new Object[size()];
            HIterator it = iterator();
            for (int i = 0; it.hasNext(); i++) res[i] = it.next();
            return res;
        }

        /**
         * Returns an array containing all of the values in this collection.
         * @param a the array into which the elements are to be stored.
         * @return an array containing the elements of this collection.
         * @throws NullPointerException if the specified array is null.
         */
        public Object[] toArray(Object[] a) {
            int s = size();
            if (a.length < s) a = (Object[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), s);
            HIterator it = iterator();
            for (int i = 0; i < s; i++) a[i] = it.next();
            if (a.length > s) a[s] = null;
            return a;
        }

        /**
         * Returns true if this collection contains all of the elements in the specified collection.
         * @param c collection to be checked for containment in this collection.
         * @return true if this collection contains all of the elements in the specified collection.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean containsAll(HCollection c) {
            HIterator it = c.iterator();
            while (it.hasNext()) if (!contains(it.next())) return false;
            return true;
        }

        /**
         * Removes all this collection's elements that are also contained in the specified collection.
         * @param c collection that defines which elements will be removed.
         * @return true if the collection changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean removeAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean mod = false;
            HIterator it = iterator();
            while (it.hasNext()) {
                if (c.contains(it.next())) {
                    it.remove();
                    mod = true;
                }
            }
            return mod;
        }

        /**
         * Retains only the elements in this collection that are contained in the specified collection.
         * @param c collection that defines which elements will be retained.
         * @return true if the collection changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean retainAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean mod = false;
            HIterator it = iterator();
            while (it.hasNext()) {
                if (!c.contains(it.next())) {
                    it.remove();
                    mod = true;
                }
            }
            return mod;
        }
    }
    

    /**
     * Inner class representing the set view of the mappings contained in the map.
     */
    private class EntrySet implements HSet {
        /**
         * Returns the number of mappings in this set.
         * @return the number of elements in this set.
         */
        public int size() { return MapAdapter.this.size(); }
        /**
         * Returns true if this set contains no elements.
         * @return true if this set is empty.
         */
        public boolean isEmpty() { return MapAdapter.this.isEmpty(); }
        /**
         * Removes all of the mappings from the map.
         */
        public void clear() { MapAdapter.this.clear(); }
        
        /**
         * Returns an iterator over the mappings (HMap.HEntry).
         * @return an HIterator over the mappings in this set.
         */
        public HIterator iterator() {
            Vector v = new Vector();
            Enumeration en = table.keys();
            while (en.hasMoreElements()) {
                Object k = en.nextElement();
                v.addElement(new MapEntry(k, table.get(k), MapAdapter.this));
            }
            return new IteratorAdapter(v.elements(), MapAdapter.this, 2);
        }

        /**
         * Returns true if this set contains the specified element (HMap.HEntry).
         * @param o element whose presence in this set is to be tested.
         * @return true if this set contains the specified element.
         * @throws NullPointerException if the specified element is null.
         */
        public boolean contains(Object o) {
            if (o == null) throw new NullPointerException();
            if (!(o instanceof HMap.HEntry)) return false;
            HMap.HEntry e = (HMap.HEntry) o;
            Object val = MapAdapter.this.get(e.getKey());
            return val != null && val.equals(e.getValue());
        }

        /**
         * Removes the specified element (HMap.HEntry) from this set if it is present.
         * @param o object to be removed from this set, if present.
         * @return true if the set contained the specified element.
         */
        public boolean remove(Object o) {
            if (contains(o)) {
                MapAdapter.this.remove(((HMap.HEntry) o).getKey());
                return true;
            }
            return false;
        }

        /**
         * Not supported in EntrySet.
         * @throws UnsupportedOperationException always.
         */
        public boolean add(Object o) { throw new UnsupportedOperationException(); }
        /**
         * Not supported in EntrySet.
         * @throws UnsupportedOperationException always.
         */
        public boolean addAll(HCollection c) { throw new UnsupportedOperationException(); }
        /**
         * Returns an array containing all of the Entry objects in this set.
         * @return an array containing all of the elements in this set.
         */
        public Object[] toArray() {
            Object[] res = new Object[size()];
            HIterator it = iterator();
            for (int i = 0; it.hasNext(); i++) res[i] = it.next();
            return res;
        }
        /**
         * Returns an array containing all of the Entry objects in this set.
         * @param a the array into which the elements are to be stored.
         * @return an array containing the elements of this set.
         * @throws NullPointerException if the specified array is null.
         */
        public Object[] toArray(Object[] a) {
            int s = size();
            if (a.length < s) a = (Object[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), s);
            HIterator it = iterator();
            for (int i = 0; i < s; i++) a[i] = it.next();
            if (a.length > s) a[s] = null;
            return a;
        }
        /**
         * Returns true if this set contains all of the elements in the specified collection.
         * @param c collection to be checked for containment in this set.
         * @return true if this set contains all of the elements in the specified collection.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean containsAll(HCollection c) {
            HIterator it = c.iterator();
            while (it.hasNext()) if (!contains(it.next())) return false;
            return true;
        }
        /**
         * Removes all this set's elements that are also contained in the specified collection.
         * @param c collection containing elements to be removed.
         * @return true if this set changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean removeAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean mod = false;
            HIterator it = c.iterator();
            while (it.hasNext()) mod |= remove(it.next());
            return mod;
        }
        /**
         * Retains only the elements in this set that are contained in the specified collection.
         * @param c collection containing elements to be retained.
         * @return true if this set changed as a result of the call.
         * @throws NullPointerException if the specified collection is null.
         */
        public boolean retainAll(HCollection c) {
            if (c == null) throw new NullPointerException();
            boolean mod = false;
            HIterator it = iterator();
            while (it.hasNext()) {
                if (!c.contains(it.next())) {
                    it.remove();
                    mod = true;
                }
            }
            return mod;
        }
    }

    /**
     * Compares the specified object with this map for equality.
     * @param o object to be compared for equality with this map.
     * @return true if the specified object is equal to this map.
     */
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof HMap)) return false;
        HMap m = (HMap) o;
        if (m.size() != size()) return false;
        try {
            HIterator i = entrySet().iterator();
            while (i.hasNext()) {
                HMap.HEntry e = (HMap.HEntry) i.next();
                Object key = e.getKey();
                Object value = e.getValue();
                if (!value.equals(m.get(key))) return false;
            }
        } catch (Exception unused) { return false; }
        return true;
    }

    /**
     * Returns the hash code value for this map.
     * @return the hash code value for this map.
     */
    public int hashCode() {
        int h = 0;
        HIterator i = entrySet().iterator();
        while (i.hasNext()) h += i.next().hashCode();
        return h;
    }


}