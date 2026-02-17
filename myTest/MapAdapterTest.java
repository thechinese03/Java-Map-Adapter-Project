package myTest;

import myAdapter.*;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;




/**
 * <b>Summary:</b> This test suite provides a comprehensive validation of the MapAdapter class, 
 * ensuring full compliance with the J2SE 1.4.2 HMap specifications[cite: 11]. It covers all 
 * functional requirements, including the mandatory backing behavior between the map and its 
 * collection views (KeySet, Values, EntrySet)[cite: 11].
 * * <b>Test Case Design:</b> The design follows the Test Driven Development (TDD) methodology[cite: 14]. 
 * It is structured into logical groups: Fundamental Operations, Iterator Behavior, 
 * Collection Views, Exceptional Cases (Robustness), and Stress Testing. Each group 
 * targets specific contract requirements of the HMap interface[cite: 9, 11].
 */
public class MapAdapterTest {
    private HMap map;

    @Before
    public void setup() {
        map = new MapAdapter();
    }



    //Basic scenarios
    /**
     * <b>Summary:</b> Test the size of a newly created map.
     * <b>Test Case Design:</b> Structural test to verify the initial state of the adapter.
     * <b>Pre-conditions:</b> A new MapAdapter instance.
     * <b>Post-conditions:</b> The map remains unchanged.
     * <b>Expected Results:</b> size() must return 0.
     */
    @Test
    public void testEmptyMapSize() {
        assertEquals("New map must be empty", 0, map.size());
    }
    /**
     * <b>Summary:</b> Basic insertion and retrieval test.
     * <b>Test Case Design:</b> Functional test of put and get with simple String objects.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map contains one key-value pair.
     * <b>Expected Results:</b> put returns null, size is 1, get returns the inserted value.
     */
    @Test
    public void testPutSimple() {
        Object old = map.put("key1", "val1");
        assertNull("Put on new key should return null", old);
        assertEquals("Size should be 1", 1, map.size());
        assertEquals("Should retrieve val1", "val1", map.get("key1"));
    }
    /**
     * <b>Summary:</b> Test put with null key.
     * <b>Test Case Design:</b> Negative testing to verify null key restriction.
     * <b>Pre-conditions:</b> Map is initialized.
     * <b>Post-conditions:</b> Map state remains unchanged.
     * <b>Expected Results:</b> NullPointerException is thrown as per Hashtable/HMap contract.
     */
    @Test(expected = NullPointerException.class)
    public void testPutNullKey() {
        map.put(null, "value");
    }
    /**
     * <b>Summary:</b> Test put with null value.
     * <b>Test Case Design:</b> Negative testing to verify null value restriction.
     * <b>Pre-conditions:</b> Map is initialized.
     * <b>Post-conditions:</b> Map state remains unchanged.
     * <b>Expected Results:</b> NullPointerException is thrown.
     */
    @Test(expected = NullPointerException.class)
    public void testPutNullValue() {
        map.put("key", null);
    }
    /**
     * <b>Summary:</b> Test updating an existing key.
     * <b>Test Case Design:</b> Functional test to verify value replacement for a duplicate key.
     * <b>Pre-conditions:</b> Map contains one mapping ("key1" -> "val1").
     * <b>Post-conditions:</b> Map contains ("key1" -> "val2"), size remains 1.
     * <b>Expected Results:</b> put returns "val1" (the old value).
     */
    @Test
    public void testPutDuplicateKey() {
        map.put("key1", "val1");
        Object old = map.put("key1", "val2");
        assertEquals("Should return old value val1", "val1", old);
        assertEquals("New value should be val2", "val2", map.get("key1"));
        assertEquals("Size should still be 1", 1, map.size());
    }
    /**
     * <b>Summary:</b> Test removing a non-existent key.
     * <b>Test Case Design:</b> Boundary test on remove operation.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map remains empty.
     * <b>Expected Results:</b> remove returns null.
     */
    @Test
    public void testRemoveMissingKey() {
        assertNull("Removing non-existent key returns null", map.remove("missing"));
    }
    /**
     * <b>Summary:</b> Test containsValue on an empty map.
     * <b>Test Case Design:</b> Functional test on empty state.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map remains empty.
     * <b>Expected Results:</b> containsValue returns false.
     */
    @Test
    public void testContainsValueOnEmptyMap() {
        assertFalse("Empty map should not contain any value", map.containsValue("any"));
    }
    /**
     * <b>Summary:</b> Test containsKey on an empty map.
     * <b>Test Case Design:</b> Functional test on empty state.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map remains empty.
     * <b>Expected Results:</b> containsKey returns false.
     */
    @Test
    public void testContainsKeyOnEmptyMap() {
        assertFalse("Empty map should not contain any key", map.containsKey("any"));
    }
    /**
     * <b>Summary:</b> Test get on an empty map.
     * <b>Test Case Design:</b> Functional test on empty state.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Expected Results:</b> get returns null.
     */
    @Test
    public void testGetOnEmptyMap() {
        assertNull("Get on empty map should return null", map.get("any"));
    }
    /**
     * <b>Summary:</b> Test remove on an empty map.
     * <b>Test Case Design:</b> Functional test on empty state.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Expected Results:</b> remove returns null.
     */
    @Test
    public void testRemoveOnEmptyMap() {
        assertNull("Remove on empty map should return null", map.remove("any"));
    }
    /**
     * <b>Summary:</b> Test multiple clear operations.
     * <b>Test Case Design:</b> Robustness test to ensure clear is idempotent on empty state.
     * <b>Pre-conditions:</b> Map contains one mapping.
     * <b>Post-conditions:</b> Map is empty.
     * <b>Expected Results:</b> size is 0 after multiple calls.
     */
    @Test
    public void testMultipleClear() {
        map.put("1", "A");
        map.clear();
        map.clear();
        map.clear();
        assertEquals("Multiple clear should not affect the empty state", 0, map.size());
    }
    /**
     * <b>Summary:</b> Test size consistency after a failed remove.
     * <b>Test Case Design:</b> Functional test to ensure size isn't corrupted by missing keys.
     * <b>Pre-conditions:</b> Map has one element.
     * <b>Post-conditions:</b> Map still has one element.
     * <b>Expected Results:</b> size remains 1.
     */
    @Test
    public void testSizeAfterFailedRemove() {
        map.put("1", "A");
        map.remove("non-existent");
        assertEquals("Size should remain 1 if remove fails", 1, map.size());
    }
    /**
     * <b>Summary:</b> Test using empty strings as keys and values.
     * <b>Test Case Design:</b> Boundary test for String objects.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map contains one empty-string mapping.
     * <b>Expected Results:</b> containsKey("") returns true, get returns "".
     */
    @Test
    public void putEmptyString() {
        map.put("", "");
        assertTrue(map.containsKey(""));
        assertEquals("", map.get(""));
    }
    /**
     * <b>Summary:</b> Stress test with 500 entries.
     * <b>Test Case Design:</b> Performance/Massive data test.
     * <b>Pre-conditions:</b> Map is empty.
     * <b>Post-conditions:</b> Map is empty after clear.
     * <b>Expected Results:</b> size reaches 500 then 0.
     */
    @Test
    public void largeAmountOfData() {
        for(int i = 0; i < 500; i++) map.put("K" + i, i);
        assertEquals(500, map.size());
        map.clear();
        assertEquals(0, map.size());
    }
    /**
     * <b>Summary:</b> Test using Integer keys.
     * <b>Test Case Design:</b> Data type compatibility test.
     * <b>Expected Results:</b> Integer key is correctly stored and recognized.
     */
    @Test 
    public void testType_Integer() { map.put(new Integer(1), "V"); assertTrue(map.containsKey(new Integer(1))); }
    /**
     * <b>Summary:</b> Test using Double keys.
     * <b>Test Case Design:</b> Data type compatibility test.
     * <b>Expected Results:</b> Double key is correctly stored and recognized.
     */
    @Test 
    public void testType_Double() { map.put(new Double(1.1), "V"); assertTrue(map.containsKey(new Double(1.1))); }
    /**
     * <b>Summary:</b> Test using Boolean keys.
     * <b>Test Case Design:</b> Data type compatibility test.
     * <b>Expected Results:</b> Boolean key is correctly stored and recognized.
     */
    @Test 
    public void testType_Boolean() { map.put(new Boolean(true), "V"); assertTrue(map.containsKey(new Boolean(true))); }
    /**
     * <b>Summary:</b> Test using Byte keys.
     * <b>Test Case Design:</b> Data type compatibility test.
     * <b>Expected Results:</b> Byte key is correctly stored and recognized.
     */
    @Test 
    public void testType_Byte() { map.put(new Byte((byte)1), "V"); assertTrue(map.containsKey(new Byte((byte)1))); }
    /**
     * <b>Summary:</b> Test mixing different key types.
     * <b>Test Case Design:</b> Heterogeneous data test.
     * <b>Pre-conditions:</b> Empty map.
     * <b>Post-conditions:</b> Map contains a String key and an Integer key.
     * <b>Expected Results:</b> size is 2.
     */
    @Test 
    public void testType_Mix() { 
        map.put("S", "V"); map.put(new Integer(1), "V"); 
        assertEquals(2, map.size());
    }
    /**
     * <b>Summary:</b> Retrieval test with Integer(1).
     * <b>Test Case Design:</b> Data consistency test.
     * <b>Expected Results:</b> Returns "One".
     */
    @Test
    public void testPutGet_I1() { 
        map.put(new Integer(1), "One"); 
        assertEquals("One", map.get(new Integer(1))); 
    }
    /**
     * <b>Summary:</b> Retrieval test with Integer(2).
     * <b>Test Case Design:</b> Data consistency test.
     * <b>Expected Results:</b> Returns "Two".
     */
    @Test
    public void testPutGet_I2() { 
        map.put(new Integer(2), "Two"); 
        assertEquals("Two", map.get(new Integer(2)));
    }
    /**
     * <b>Summary:</b> Retrieval test with Integer(3).
     * <b>Test Case Design:</b> Data consistency test.
     * <b>Expected Results:</b> Returns "Three".
     */
    @Test
    public void testPutGet_I3() { 
        map.put(new Integer(3), "Three"); 
        assertEquals("Three", map.get(new Integer(3))); 
    }
    /**
     * <b>Summary:</b> Retrieval test with Double(1.1).
     * <b>Test Case Design:</b> Data consistency test.
     * <b>Expected Results:</b> Returns "1.1".
     */
    @Test
    public void testPutGet_D1() { 
        map.put(new Double(1.1), "1.1"); 
        assertEquals("1.1", map.get(new Double(1.1))); 
    }
    /**
     * <b>Summary:</b> Retrieval test with Double(2.2).
     * <b>Test Case Design:</b> Data consistency test.
     * <b>Expected Results:</b> Returns "2.2".
     */
    @Test
    public void testPutGet_D2() { 
        map.put(new Double(2.2), "2.2"); 
        assertEquals("2.2", map.get(new Double(2.2))); 
    }
    /**
     * <b>Summary:</b> Test removal using an Integer key.
     * <b>Test Case Design:</b> Functional test of removal with Object keys.
     * <b>Pre-conditions:</b> Map contains Integer(100).
     * <b>Post-conditions:</b> Key is no longer in the map.
     * <b>Expected Results:</b> containsKey returns false.
     */
    @Test
    public void testRemove_Integer() {
        map.put(new Integer(100), "Value");
        map.remove(new Integer(100));
        assertFalse(map.containsKey(new Integer(100)));
    }




    //KeySet, EntrySet, Values etc...
    /**
     * <b>Summary:</b> Verification of keySet size consistency.
     * <b>Test Case Design:</b> Structural test to verify if the keySet view reflects the map size.
     * <b>Pre-conditions:</b> Map contains 2 mappings.
     * <b>Post-conditions:</b> Map remains unchanged.
     * <b>Expected Results:</b> keySet.size() must be 2.
     */
    @Test
    public void keySet_Size() {
        map.put("k1", "v1");
        map.put("k2", "v2");
        HSet keys = map.keySet();
        assertEquals("KeySet size must match map size", 2, keys.size());
    }
    /**
     * <b>Summary:</b> Test backing behavior: removal from keySet.
     * <b>Test Case Design:</b> Behavioral test to verify that removing an element from the keySet view removes the corresponding mapping from the map.
     * <b>Pre-conditions:</b> Map contains one entry.
     * <b>Post-conditions:</b> Map becomes empty.
     * <b>Expected Results:</b> map.containsKey returns false and size is 0.
     */
    @Test
    public void keySet_RemoveBacking() {
        map.put("k1", "v1");
        HSet keys = map.keySet();
        keys.remove("k1");
        assertFalse("Map should not contain the key anymore", map.containsKey("k1"));
        assertEquals("Map size should be 0", 0, map.size());
    }
    /**
     * <b>Summary:</b> Test illegal addition to keySet.
     * <b>Test Case Design:</b> Negative testing to verify that keySet does not support the add operation.
     * <b>Expected Results:</b> UnsupportedOperationException is thrown.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void kKeySet_AddNotSupported() {
        map.keySet().add("newKey");
    }
    /**
     * <b>Summary:</b> Test clear operation on keySet.
     * <b>Test Case Design:</b> Verification of the backing effect of the clear() method.
     * <b>Pre-conditions:</b> Map populated with 2 entries.
     * <b>Post-conditions:</b> Map is empty.
     * <b>Expected Results:</b> map.isEmpty() returns true.
     */
    @Test
    public void keySet_ClearBacking() {
        map.put("1", "A");
        map.put("2", "B");
        map.keySet().clear();
        assertTrue("Clearing keySet must clear the map", map.isEmpty());
    }
    /**
     * <b>Summary:</b> Test containsAll on keySet.
     * <b>Test Case Design:</b> Functional test to check subset verification.
     * <b>Expected Results:</b> Returns true if all keys in the argument are in the keySet.
     */
    @Test
    public void keySet_ContainsAllConsistent() {
        map.put("1", "A");
        map.put("2", "B");
        HMap m2 = new MapAdapter();
        m2.put("1", "A");
        assertTrue("KeySet should containAll of a smaller keySet", map.keySet().containsAll(m2.keySet()));
    }
    /**
     * <b>Summary:</b> Test partial removeAll on keySet.
     * <b>Test Case Design:</b> Functional test to verify partial key removal via a collection.
     * <b>Expected Results:</b> Only keys present in the argument are removed from the map.
     */
    @Test
    public void keySet_RemoveAllPartial() {
        map.put("1", "A");
        map.put("2", "B");
        HMap m2 = new MapAdapter();
        m2.put("1", "X");
        m2.put("3", "Z");
        map.keySet().removeAll(m2.keySet());
        assertEquals("Should have removed only '1'", 1, map.size());
        assertTrue(map.containsKey("2"));
    }
    /**
     * <b>Summary:</b> Test removeAll with an empty collection.
     * <b>Test Case Design:</b> Boundary test with empty input.
     * <b>Expected Results:</b> Returns false as no changes were made.
     */
    @Test
    public void removeAll_EmptyCollection() {
        map.put("K", "V");
        assertFalse("Removing empty collection should return false", 
                     map.keySet().removeAll(new MapAdapter().keySet()));
        assertEquals(1, map.size());
    }
    /**
     * <b>Summary:</b> Test retainAll on keySet.
     * <b>Test Case Design:</b> Functional test to verify that only specified keys are kept.
     * <b>Expected Results:</b> Keys not present in the collection are removed from the map.
     */
    @Test
    public void keySet_RetainAll_PartialOverlap() {
        map.put("A", "1"); map.put("B", "2"); map.put("C", "3");
        HMap other = new MapAdapter();
        other.put("A", "1"); other.put("C", "3"); other.put("Z", "9");
        
        map.keySet().retainAll(other.keySet());
        assertEquals(2, map.size());
        assertTrue(map.containsKey("A") && map.containsKey("C"));
        assertFalse(map.containsKey("B"));
    }
    /**
     * <b>Summary:</b> Test removeAll on values with duplicates.
     * <b>Test Case Design:</b> Verification that all instances of a value are removed when using removeAll.
     * <b>Expected Results:</b> All keys associated with the specified values are removed.
     */
    @Test
    public void removeAll_WithDuplicates() {
        map.put("1", "X"); map.put("2", "Y"); map.put("3", "X");
        HMap other = new MapAdapter();
        other.put("A", "X");
        
        map.values().removeAll(other.values());
        assertEquals("All instances of 'X' should be gone", 1, map.size());
        assertTrue(map.containsValue("Y"));
    }
    /**
     * <b>Summary:</b> Verification of values collection size.
     */
    @Test
    public void testValuesSize() {
        map.put("1", "A");
        map.put("2", "B");
        HCollection values = map.values();
        assertEquals("Values size must be 2", 2, values.size());
    }
    /**
     * <b>Summary:</b> Verification of contains in values collection.
     */
    @Test
    public void testValuesContains() {
        map.put("1", "A");
        HCollection vals = map.values();
        assertTrue("Values must contain 'A'", vals.contains("A"));
        assertFalse("Values must not contain 'B'", vals.contains("B"));
    }
    /**
     * <b>Summary:</b> Test backing behavior for values removal.
     */
    @Test
    public void testValuesRemoveBacking() {
        map.put("1", "A");
        map.put("2", "B");
        HCollection vals = map.values();
        vals.remove("A");
        assertEquals("Map size must be 1 after removing from values", 1, map.size());
        assertFalse("Map should not contain key '1' anymore", map.containsKey("1"));
    }
    /**
     * <b>Summary:</b> Test clear operation on values view.
     */
    @Test
    public void testValuesClear() {
        map.put("1", "A");
        map.put("2", "B");
        map.values().clear();
        assertTrue("Map must be empty after values.clear()", map.isEmpty());
    }
    /**
     * <b>Summary:</b> Test isEmpty on values view.
     */
    @Test 
    public void testValues_IsEmpty() { assertTrue(map.values().isEmpty()); }
    /**
     * <b>Summary:</b> Test size consistency after clearing values.
     */
    @Test 
    public void testValues_SizeAfterClear() { map.put("K","V"); map.values().clear(); assertEquals(0, map.size()); }
    /**
     * <b>Summary:</b> Test toArray on empty values collection.
     */
    @Test 
    public void testValues_ToArrayEmpty() { assertEquals(0, map.values().toArray().length); }
    /**
     * <b>Summary:</b> Test contains with multiple identical values.
     */
    @Test 
    public void testValues_ContainsMany() { 
        map.put("1","A"); map.put("2","B"); map.put("3","A");
        assertTrue(map.values().contains("A"));
        assertTrue(map.values().contains("B"));
    }
    /**
     * <b>Summary:</b> Test removing a duplicated value via values view.
     * <b>Test Case Design:</b> Verification that only the first occurrence is removed.
     */
    @Test public void testValues_RemoveDuplicateValue() {
        map.put("1","A"); map.put("2","A");
        map.values().remove("A");
        assertEquals(1, map.size());
    }
    /**
     * <b>Summary:</b> Test remove behavior with multiple occurrences.
     */
    @Test
    public void testValuesRemoveMultipleOccurrences() {
        map.put("1", "A");
        map.put("2", "A");
        map.put("3", "A");
        map.values().remove("A");
        assertEquals("Remove on values should only remove ONE instance", 2, map.size());
    }
    /**
     * <b>Summary:</b> Test containsAll for values view.
     */
    @Test
    public void testValuesContainsAll() {
        map.put("1", "A");
        map.put("2", "B");
        HMap m2 = new MapAdapter();
        m2.put("X", "A");
        assertTrue("Values should containAll 'A'", map.values().containsAll(m2.values()));
    }
    /**
     * <b>Summary:</b> Test entrySet contains.
     */
    @Test
    public void testEntrySetContains() {
        map.put("key", "value");
        HSet entries = map.entrySet();
        HIterator it = entries.iterator();
        Object entry = it.next();
        assertTrue("EntrySet must contain the entry", entries.contains(entry));
    }
    /**
     * <b>Summary:</b> Test setValue backing on Entry objects.
     * <b>Test Case Design:</b> Behavioral test to ensure Entry.setValue updates the map.
     */
    @Test
    public void testEntrySetValueBacking() {
        map.put("k1", "v1");
        HIterator it = map.entrySet().iterator();
        HMap.HEntry entry = (HMap.HEntry) it.next();
        
        Object oldVal = entry.setValue("newV1");
        
        assertEquals("Old value should be v1", "v1", oldVal);
        assertEquals("Map must reflect the new value", "newV1", map.get("k1"));
    }
    /**
     * <b>Summary:</b> Massive data insertion test.
     */
    @Test
    public void testMassivePut() {
        for (int i = 0; i < 100; i++) {
            map.put("key" + i, "val" + i);
        }
        assertEquals("Size must be 100", 100, map.size());
        for (int i = 0; i < 100; i++) {
            assertEquals("Check val" + i, "val" + i, map.get("key" + i));
        }
    }
    /**
     * <b>Summary:</b> Test mass removal via iterator.
     */
    @Test
    public void testMassiveIteratorRemove() {
        for (int i = 0; i < 100; i++) map.put(new Integer(i), "V");
        HIterator it = map.keySet().iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
        assertTrue("Map must be empty after removing 100 elements via iterator", map.isEmpty());
    }
    /**
     * <b>Summary:</b> Test equality between Entry objects.
     */
    @Test 
    public void testEntry_Equals() {
        map.put("K","V");
        HMap.HEntry e1 = (HMap.HEntry) map.entrySet().iterator().next();
        map.clear(); 
        map.put("K","V");
        HMap.HEntry e2 = (HMap.HEntry) map.entrySet().iterator().next();
        assertTrue(e1.equals(e2));
    }
    /**
     * <b>Summary:</b> Test hashCode contract for Entry objects.
     */
    @Test 
    public void testEntry_HashCode() {
        map.put("K","V");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        int expected = "K".hashCode() ^ "V".hashCode();
        assertEquals(expected, e.hashCode());
    }
    /**
     * <b>Summary:</b> Verification of setValue return value.
     */
    @Test
    public void testEntrySetValueReturnOld() {
        map.put("K", "Old");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        Object old = e.setValue("New");
        assertEquals("setValue must return the previous value", "Old", old);
    }
    /**
     * <b>Summary:</b> Test inequality of Entries with different values.
     */
    @Test
    public void testEntryEqualsSameKeyDifferentValue() {
        map.put("K", "V1");
        HMap.HEntry e1 = (HMap.HEntry) map.entrySet().iterator().next();
        HMap m2 = new MapAdapter();
        m2.put("K", "V2");
        HMap.HEntry e2 = (HMap.HEntry) m2.entrySet().iterator().next();
        assertFalse("Entries with same key but different values are not equal", e1.equals(e2));
    }
    /**
     * <b>Summary:</b> Cross-view removal test: entrySet removal affects keySet.
     */
    @Test
    public void entrySetRemove_AffectsKeySet() {
        map.put("K", "V");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        map.entrySet().remove(e);
        assertFalse(map.keySet().contains("K"));
    }
    /**
     * <b>Summary:</b> Cross-view removal test: values removal affects entrySet.
     */
    @Test
    public void valuesRemove_AffectsEntrySet() {
        map.put("K", "V");
        map.values().remove("V");
        assertTrue(map.entrySet().isEmpty());
    }
    /**
     * <b>Summary:</b> Verification of value modification during iteration.
     */
    @Test
    public void testEntrySet_Iteration_ModifyValue() {
        map.put("K1", "V1");
        HIterator it = map.entrySet().iterator();
        HMap.HEntry entry = (HMap.HEntry) it.next();
        entry.setValue("Changed");
        assertEquals("Map should reflect change via Entry", "Changed", map.get("K1"));
    }
    /**
     * <b>Summary:</b> Verify map size after entrySet removal.
     */
    @Test
    public void entrySet_SizeCheck() {
        map.put("1", "A"); map.put("2", "B"); map.put("3", "C");
        HIterator it = map.entrySet().iterator();
        it.next();
        it.remove();
        assertEquals(2, map.size());
    }
    /**
     * <b>Summary:</b> Test containsAll for entrySet view.
     */
    @Test
    public void entrySet_ContainsAll() {
        map.put("1", "A"); map.put("2", "B");
        HMap m2 = new MapAdapter();
        m2.put("1", "A");
        assertTrue(map.entrySet().containsAll(m2.entrySet()));
    }
    /**
     * <b>Summary:</b> Test entry hashCode stability and change.
     */
    @Test
    public void entryHashCode_Stability() {
        map.put("Key", "Val");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        int h1 = e.hashCode();
        e.setValue("NewVal");
        int h2 = e.hashCode();
        assertNotEquals("HashCode must change if value changes", h1, h2);
    }
    /**
     * <b>Summary:</b> Comparative test of entry equality and hash codes.
     */
    @Test
    public void testEntrySet_EntryEquals() {
        map.put("K", "V");
        HMap.HEntry e1 = (HMap.HEntry) map.entrySet().iterator().next();
        HMap m2 = new MapAdapter();
        m2.put("K", "V");
        HMap.HEntry e2 = (HMap.HEntry) m2.entrySet().iterator().next();
        assertTrue("Entries with same K,V must be equal", e1.equals(e2));
        assertEquals(e1.hashCode(), e2.hashCode());
    }
    /**
     * <b>Summary:</b> Test entry equality against null and incompatible types.
     */
    @Test
    public void entry_Equals_AgainstNullAndOtherTypes() {
        map.put("K", "V");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        assertFalse(e.equals(null));
        assertFalse(e.equals("Just a string"));
    }
    /**
     * <b>Summary:</b> Verification of entry setValue return value.
     */
    @Test
    public void entry_SetValue_ReturnOldValue() {
        map.put("K", "Old");
        HMap.HEntry e = (HMap.HEntry) map.entrySet().iterator().next();
        Object old = e.setValue("New");
        assertEquals("Old", old);
        assertEquals("New", map.get("K"));
    }
    /**
     * <b>Summary:</b> Test isEmpty on empty keySet.
     */
    @Test
    public void testKeySetIsEmpty() { assertTrue(map.keySet().isEmpty()); }
    /**
     * <b>Summary:</b> Test isEmpty on populated keySet.
     */
    @Test
    public void testKeySetNotEmpty() {
        map.put("K", "V");
        assertFalse(map.keySet().isEmpty());
    }
    /**
     * <b>Summary:</b> Functional test of containsAll on keySet.
     */
    @Test
    public void testKeySetContainsAll() {
        map.put("1", "A");
        map.put("2", "B");
        HMap tempMap = new MapAdapter();
        tempMap.put("1", "A");
        
        assertTrue("KeySet should contain '1'", map.keySet().containsAll(tempMap.keySet()));
    }
    /**
     * <b>Summary:</b> Functional test of removeAll on keySet.
     */
    @Test
    public void testKeySetRemoveAll() {
        map.put("1", "A");
        map.put("2", "B");
        HMap tempMap = new MapAdapter();
        tempMap.put("1", "A");
        
        map.keySet().removeAll(tempMap.keySet());
        assertEquals("Size needs be 1 after method removeAll", 1, map.size());
        assertFalse("Should not contain '1'", map.containsKey("1"));
    }
    /**
     * <b>Summary:</b> Basic test of retainAll on keySet.
     */
    @Test
    public void keySet_RetainAll_Basic() {
        map.put("1", "A"); map.put("2", "B"); map.put("3", "C");
        HMap m2 = new MapAdapter();
        m2.put("1", "A"); m2.put("3", "C");
        map.keySet().retainAll(m2.keySet());
        assertEquals(2, map.size());
        assertFalse(map.containsKey("2"));
    }
    /**
     * <b>Summary:</b> Test retainAll on values view with duplicates.
     */
    @Test
    public void values_RetainAll_Duplicates() {
        map.put("1", "A"); map.put("2", "A"); map.put("3", "B");
        HMap m2 = new MapAdapter();
        m2.put("X", "A");
        map.values().retainAll(m2.values());
        assertEquals(2, map.size());
        assertFalse(map.values().contains("B"));
    }


    


    //Iterator
    /**
     * <b>Summary:</b> Test basic removal via iterator.
     * <b>Test Case Design:</b> Behavioral test of the iterator's remove method on the keySet view.
     * <b>Pre-conditions:</b> Map contains 2 mappings.
     * <b>Post-conditions:</b> Map size is reduced to 1.
     * <b>Expected Results:</b> The element returned by next() is correctly removed from the underlying map.
     */
    @Test
    public void testIteratorRemove() {
        map.put("1", "A");
        map.put("2", "B");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        assertEquals("Size should be 1 after iterator remove", 1, map.size());
    }
    /**
     * <b>Summary:</b> Test illegal double removal.
     * <b>Test Case Design:</b> Negative testing to ensure remove() cannot be called twice for a single next().
     * <b>Expected Results:</b> IllegalStateException is thrown on the second call.
     */
    @Test(expected = IllegalStateException.class)
    public void testIteratorDoubleRemove() {
        map.put("1", "A");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test next() on empty iterator.
     * <b>Expected Results:</b> java.util.NoSuchElementException is thrown.
     */
    @Test(expected = java.util.NoSuchElementException.class)
    public void testIteratorEmptyNext() { map.keySet().iterator().next(); }
    /**
     * <b>Summary:</b> Test hasNext() on empty collection.
     * <b>Expected Results:</b> Returns false.
     */
    @Test
    public void testIteratorHasNextEmpty() { assertFalse(map.values().iterator().hasNext()); }
    /**
     * <b>Summary:</b> Test single element iteration sequence.
     * <b>Test Case Design:</b> Structural test of the iteration cycle (hasNext -> next -> hasNext).
     * <b>Expected Results:</b> hasNext is true, then next returns the element, then hasNext becomes false.
     */
    @Test
    public void testIteratorSequence_1() {
        map.put("1", "A");
        HIterator it = map.keySet().iterator();
        assertTrue(it.hasNext());
        assertEquals("1", it.next());
        assertFalse(it.hasNext());
    }
    /**
     * <b>Summary:</b> Test multiple removals during a full traversal.
     * <b>Pre-conditions:</b> Map contains 2 elements.
     * <b>Post-conditions:</b> Map is empty.
     * <b>Expected Results:</b> All elements are successfully removed via iterator calls.
     */
    @Test
    public void testIteratorMultipleRemoves_01() {
        map.put("1", "A"); map.put("2", "B");
        HIterator it = map.keySet().iterator();
        it.next(); it.remove();
        it.next(); it.remove();
        assertTrue(map.isEmpty());
    }
    /**
     * <b>Summary:</b> Test remove() without calling next().
     * <b>Expected Results:</b> IllegalStateException is thrown.
     */
    @Test(expected = IllegalStateException.class)
    public void testIterator_RemoveBeforeNext() { map.put("1","A"); map.keySet().iterator().remove(); }
    /**
     * <b>Summary:</b> Stress test for full value traversal.
     * <b>Test Case Design:</b> Functional test with 50 elements to ensure iterator visits all nodes.
     * <b>Expected Results:</b> The count of next() calls equals the original map size.
     */
    @Test 
    public void testIterator_FullScanValues() {
        for(int i=0; i<50; i++) map.put("K"+i, "V"+i);
        HIterator it = map.values().iterator();
        int count = 0; while(it.hasNext()) { it.next(); count++; }
        assertEquals(50, count);
    }
    /**
     * <b>Summary:</b> Test iteration beyond collection boundaries.
     * <b>Expected Results:</b> NoSuchElementException is thrown.
     */
    @Test(expected = java.util.NoSuchElementException.class)
    public void testIteratorNextBeyondEnd() {
        map.put("1", "A");
        HIterator it = map.keySet().iterator();
        it.next();
        it.next();
    }
    /**
     * <b>Summary:</b> Verify that iterator removal updates all map views.
     * <b>Test Case Design:</b> Structural test to verify cross-view consistency after removal.
     * <b>Expected Results:</b> Removing an entry via entrySet iterator clears keySet and values views.
     */
    @Test
    public void testIteratorRemoveUpdatesAllViews() {
        map.put("1", "A");
        HIterator it = map.entrySet().iterator();
        it.next();
        it.remove();
        assertEquals("Map should be empty", 0, map.size());
        assertEquals("KeySet should be empty", 0, map.keySet().size());
        assertEquals("Values should be empty", 0, map.values().size());
    }
    /**
     * <b>Summary:</b> Test hasNext() state after a remove() operation.
     * <b>Test Case Design:</b> Verification of iterator cursor position after removal.
     */
    @Test
    public void testIteratorHasNextAfterRemove() {
        map.put("1", "A");
        map.put("2", "B");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        assertTrue("Should still have one element", it.hasNext());
        it.next();
        assertFalse("Should be finished", it.hasNext());
    }
    /**
     * <b>Summary:</b> Ensure hasNext() is idempotent for keySet.
     */
    @Test
    public void keySet_MultipleHasNext() {
        map.put("K", "V");
        HIterator it = map.keySet().iterator();
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());
        assertEquals("K", it.next());
    }
    /**
     * <b>Summary:</b> Ensure hasNext() is idempotent for values.
     */
    @Test
    public void Values_MultipleHasNext() {
        map.put("K", "V");
        HIterator it = map.values().iterator();
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());
        assertEquals("V", it.next());
    }
    /**
     * <b>Summary:</b> Test double remove on keySet iterator.
     * <b>Expected Results:</b> IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void remove_CalledTwice() {
        map.put("1", "A");
        map.put("2", "B");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test hasNext on an empty iterator instance.
     */
    @Test 
    public void empty_HasNext() { 
        HIterator it = map.keySet().iterator();
        assertFalse(it.hasNext());
    }
    /**
     * <b>Summary:</b> Test immediate removal call on keySet iterator.
     * <b>Expected Results:</b> IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void removeIt_Immediately() {
        map.put("K", "V");
        HIterator it = map.keySet().iterator();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test iterator behavior after external map modification (Concurrent Modification).
     * <b>Test Case Design:</b> In CLDC 1.1 environments, verify if iterator reflects external clears.
     */
    @Test
    public void concurrent_Modification() {
        map.put("1", "A");
        HIterator it = map.keySet().iterator();
        map.clear();
        assertFalse("Iterator should realize map is now empty", it.hasNext());
    }
    /**
     * <b>Summary:</b> Verification of exception throwing for multiple removes.
     */
    @Test(expected = IllegalStateException.class)
    public void doubleRemove_ThrowsException() {
        map.put("K", "V");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test selective removal during value iteration.
     * <b>Pre-conditions:</b> Map contains keys 1, 2, 3.
     * <b>Post-conditions:</b> Key 2 is removed.
     */
    @Test
    public void values_RemoveWhileIterating() {
        map.put("1", "A"); map.put("2", "B"); map.put("3", "C");
        HIterator it = map.values().iterator();
        while(it.hasNext()) {
            if(it.next().equals("B")) it.remove();
        }
        assertEquals(2, map.size());
        assertFalse(map.containsKey("2"));
    }
    /**
     * <b>Summary:</b> Verify map update via Entry.setValue during iteration.
     */
    @Test
    public void entrySet_SetValue_UpdatesMap() {
        map.put("Key", "OldValue");
        HIterator it = map.entrySet().iterator();
        HMap.HEntry entry = (HMap.HEntry) it.next();
        entry.setValue("NewValue");
        assertEquals("Map should be updated via entry.setValue", "NewValue", map.get("Key"));
    }
    /**
     * <b>Summary:</b> Test cross-view removal between keySet and values.
     */
    @Test
    public void removeKeySet_CheckValues() {
        map.put("K1", "V1");
        map.keySet().remove("K1");
        assertFalse("Value must be gone from values()", map.values().contains("V1"));
    }
    /**
     * <b>Summary:</b> Test cross-view removal between values and entrySet.
     */
    @Test
    public void removeValues_CheckEntrySet() {
        map.put("K1", "V1");
        map.values().remove("V1");
        assertEquals("EntrySet must be empty", 0, map.entrySet().size());
    }
    /**
     * <b>Summary:</b> Test iterator state after a direct clear() on the map.
     */
    @Test
    public void clearMap_CheckIterators() {
        map.put("K1", "V1");
        HIterator it = map.keySet().iterator();
        map.clear();
        assertFalse("Iterator of empty map should not have next", it.hasNext());
    }
    /**
     * <b>Summary:</b> Verify that an existing Entry object reflects value updates.
     */
    @Test
    public void valueUpdate_ReflectedInEntrySet() {
        map.put("K", "V1");
        HIterator it = map.entrySet().iterator();
        HMap.HEntry e = (HMap.HEntry) it.next();
        
        map.put("K", "V2");
        assertEquals("Entry must show new value V2", "V2", e.getValue());
    }
    /**
     * <b>Summary:</b> Check cross-view size consistency after keySet removal.
     */
    @Test
    public void removeFromKeySet_AffectsValuesSize() {
        map.put("1", "A"); map.put("2", "B");
        map.keySet().remove("1");
        assertEquals("Values collection must also decrease", 1, map.values().size());
    }





    //Equals
    /**
     * <b>Summary:</b> Test reflexivity of the equals method.
     * <b>Test Case Design:</b> Structural test to ensure that a map is equal to itself.
     * <b>Pre-conditions:</b> Map initialized but state is irrelevant.
     * <b>Expected Results:</b> equals(map) must return true.
     */
    @Test
    public void testEqualsSameMap() {
        assertTrue("Map must be equal to itself", map.equals(map));
    }
    /**
     * <b>Summary:</b> Test equals with an incompatible type.
     * <b>Test Case Design:</b> Negative testing with a non-map object.
     * <b>Expected Results:</b> equals must return false.
     */
    @Test
    public void testEqualsDifferentType() {
        assertFalse("Map should not equal a String", map.equals("not a map"));
    }
    /**
     * <b>Summary:</b> Verification of the equals and hashCode consistency contract.
     * <b>Test Case Design:</b> Functional test comparing two maps with identical content.
     * <b>Pre-conditions:</b> Two independent MapAdapter instances with same mappings.
     * <b>Expected Results:</b> Both equals returns true and hashCodes are identical.
     */
    @Test
    public void testEqualsAndHashCodeConsistency() {
        HMap map2 = new MapAdapter();
        map.put("A", "1");
        map.put("B", "2");
        map2.put("A", "1");
        map2.put("B", "2");
        assertTrue("Maps with same content must be equal", map.equals(map2));
        assertEquals("Equal maps must have same hashCode", map.hashCode(), map2.hashCode());
    }
    /**
     * <b>Summary:</b> Test equals with maps of different sizes.
     * <b>Test Case Design:</b> Boundary test to ensure size is a factor in equality.
     * <b>Expected Results:</b> equals returns false.
     */
    @Test
    public void testEqualsDifferentSize() {
        HMap map2 = new MapAdapter();
        map.put("A", "1");
        map2.put("A", "1");
        map2.put("B", "2");
        assertFalse("Maps with different sizes cannot be equal", map.equals(map2));
    }
    /**
     * <b>Summary:</b> Test equality between two empty maps.
     * <b>Expected Results:</b> Two empty MapAdapters must be equal.
     */
    @Test 
    public void testMap_EqualsEmpty() { assertTrue(map.equals(new MapAdapter())); }
    /**
     * <b>Summary:</b> Verification of empty map hashCode.
     * <b>Expected Results:</b> hashCode of an empty map must be 0.
     */
    @Test 
    public void testMap_HashCodeEmpty() { assertEquals(0, map.hashCode()); }
    /**
     * <b>Summary:</b> Test inequality of maps with same keys but different values.
     * <b>Test Case Design:</b> Functional test to ensure value content affects equality.
     */
    @Test 
    public void testMap_NotEqualsDifferentValues() {
        map.put("1","A");
        HMap m2 = new MapAdapter(); m2.put("1","B");
        assertFalse(map.equals(m2));
    }
    /**
     * <b>Summary:</b> Test equality with nested maps.
     * <b>Test Case Design:</b> Structural test to verify recursive equality checks.
     */
    @Test public void testMap_EqualsNested() {
        HMap m2 = new MapAdapter();
        map.put("MapInMap", m2);
        HMap mapCopy = new MapAdapter();
        mapCopy.put("MapInMap", m2);
        assertTrue(map.equals(mapCopy));
    }
    /**
     * <b>Summary:</b> Verification of hashCode symmetry.
     * <b>Expected Results:</b> Equivalent maps must produce the same hashCode.
     */
    @Test
    public void testMap_HashCode_Symmetry() {
        HMap m2 = new MapAdapter();
        map.put("A", "B");
        m2.put("A", "B");
        assertEquals(map.hashCode(), m2.hashCode());
    }
    /**
     * <b>Summary:</b> Test equals with a null reference.
     * <b>Expected Results:</b> Returns false as per general contract.
     */
    @Test
    public void testMap_Equals_Null() {
        assertFalse(map.equals(null));
    }
    /**
     * <b>Summary:</b> Test equals between two new empty instances.
     */
    @Test
    public void testMap_Equals_Empty() {
        HMap m2 = new MapAdapter();
        assertTrue(map.equals(m2));
    }
    /**
     * <b>Summary:</b> Verification of the symmetry property of equals.
     */
    @Test
    public void equals_Symmetry() {
        HMap m1 = new MapAdapter();
        HMap m2 = new MapAdapter();
        m1.put("A", "B");
        m2.put("A", "B");
        assertTrue(m1.equals(m2));
        assertTrue(m2.equals(m1));
    }
    /**
     * <b>Summary:</b> Verification of the transitivity property of equals.
     */
    @Test
    public void equals_Transitivity() {
        HMap m1 = new MapAdapter();
        HMap m2 = new MapAdapter();
        HMap m3 = new MapAdapter();
        m1.put("K", "V"); m2.put("K", "V"); m3.put("K", "V");
        assertTrue(m1.equals(m2) && m2.equals(m3) && m1.equals(m3));
    }
    /**
     * <b>Summary:</b> Test if hashCode changes after mutation.
     * <b>Test Case Design:</b> State-change verification.
     */
    @Test
    public void hashCode_Contract() {
        map.put("K", "V");
        int initialHash = map.hashCode();
        map.put("K2", "V2");
        assertNotEquals("HashCode must change when map content changes", initialHash, map.hashCode());
    }
    /**
     * <b>Summary:</b> Reflexivity test for a populated map.
     */
    @Test
    public void mapEqualsItself() {
        map.put("A", "B");
        assertTrue(map.equals(map));
    }
    /**
     * <b>Summary:</b> Verification of the Entry hashCode calculation.
     * <b>Test Case Design:</b> Check if Entry.hashCode follows the (key.hashCode() ^ value.hashCode()) rule.
     */
    @Test
    public void entryHashCode() {
        map.put("K", "V");
        HMap.HEntry entry = (HMap.HEntry) map.entrySet().iterator().next();
        int expected = "K".hashCode() ^ "V".hashCode();
        assertEquals("Entry hashCode must be key ^ value hashCode", expected, entry.hashCode());
    }
    /**
     * <b>Summary:</b> Verification of the Map hashCode summation.
     * <b>Test Case Design:</b> Check if Map.hashCode is the sum of its entries' hashCodes.
     */
    @Test
    public void mapHashCodeSum() {
        map.put("A", "1");
        map.put("B", "2");
        int expected = 0;
        HIterator it = map.entrySet().iterator();
        while(it.hasNext()) expected += it.next().hashCode();
        assertEquals("Map hashCode must be sum of entries hashCodes", expected, map.hashCode());
    }




    //toArray
    /**
     * <b>Summary:</b> Test simple array conversion for keySet.
     * <b>Test Case Design:</b> Structural test to verify the size of the generated array.
     * <b>Pre-conditions:</b> Map contains 2 mappings.
     * <b>Post-conditions:</b> Map remains unchanged.
     * <b>Expected Results:</b> The returned array length must be exactly 2.
     */
    @Test
    public void keySetToArray() {
        map.put("K1", "V1");
        map.put("K2", "V2");
        Object[] keys = map.keySet().toArray();
        assertEquals("Array size must be 2", 2, keys.length);
    }
    /**
     * <b>Summary:</b> Test toArray with a provided target array for values.
     * <b>Test Case Design:</b> Functional test to verify that the provided array is correctly filled with map values.
     * <b>Expected Results:</b> The target array contains the values "A" and "B" regardless of order.
     */
    @Test
    public void valuesToArrayWithParam() {
        map.put("1", "A");
        map.put("2", "B");
        String[] target = new String[2];
        map.values().toArray(target);
        boolean foundA = (target[0].equals("A") || target[1].equals("A"));
        boolean foundB = (target[0].equals("B") || target[1].equals("B"));
        assertTrue("Array should contain A & B", foundA && foundB);
    }
    /**
     * <b>Summary:</b> Stress test for keySet toArray.
     */
    @Test 
    public void keySet_ToArray_Large() {
        for(int i=0; i<20; i++) map.put("K"+i, "V"+i);
        Object[] arr = map.keySet().toArray();
        assertEquals(20, arr.length);
    }
    /**
     * <b>Summary:</b> Test toArray when the target array is smaller than the collection.
     * <b>Test Case Design:</b> Verification of the allocation of a new array if the provided one is insufficient.
     * <b>Expected Results:</b> A new array of the correct size is returned; the original target is not used for storage.
     */
    @Test 
    public void values_ToArray_TargetSmaller() {
        map.put("1", "A"); map.put("2", "B");
        String[] target = new String[1];
        Object[] res = map.values().toArray(target);
        assertEquals(2, res.length);
        assertNotSame(target, res);
    }
    /**
     * <b>Summary:</b> Test toArray when the target array is larger than the collection.
     * <b>Test Case Design:</b> Verification of null termination after the last element as per J2SE specs.
     * <b>Expected Results:</b> The original array is used, element at index [size] is set to null, following elements are preserved.
     */
    @Test 
    public void entrySet_ToArray_TargetLarger() {
        map.put("1", "A");
        Object[] target = new Object[5];
        target[4] = "Preserve";
        Object[] res = map.entrySet().toArray(target);
        assertSame(target, res);
        assertNull(target[1]);
        assertEquals("Preserve", target[4]);
    }
    /**
     * <b>Summary:</b> Test toArray on an empty keySet.
     */
    @Test
    public void keySet_toArray_Empty() {
        Object[] a = map.keySet().toArray();
        assertEquals(0, a.length);
    }
    /**
     * <b>Summary:</b> Test toArray with large provided array for values.
     */
    @Test
    public void values_toArray_LargeArray() {
        map.put("1", "A");
        Object[] target = new Object[5];
        Object[] result = map.values().toArray(target);
        assertSame(target, result);
        assertEquals("A", target[0]);
        assertNull(target[1]);
    }
    /**
     * <b>Summary:</b> Verify that entrySet.toArray() returns HEntry objects.
     */
    @Test
    public void entrySet_toArray_ClassCast() {
        map.put("K", "V");
        Object[] a = map.entrySet().toArray();
        assertTrue(a[0] instanceof HMap.HEntry);
    }
    /**
     * <b>Summary:</b> Test putAll with overlapping keys.
     * <b>Expected Results:</b> Values from the argument map overwrite existing ones for the same keys.
     */
    @Test
    public void putAll_OverwriteExisting() {
        map.put("1", "Old");
        HMap m2 = new MapAdapter();
        m2.put("1", "New");
        map.putAll(m2);
        assertEquals("New", map.get("1"));
    }
    /**
     * <b>Summary:</b> Verify that values collection order is not guaranteed.
     */
    @Test
    public void values_OrderInsensitive() {
        map.put("1", "A");
        map.put("2", "B");
        Object[] arr = map.values().toArray();
        int countA = 0, countB = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i].equals("A")) countA++;
            if(arr[i].equals("B")) countB++;
        }
        assertEquals(1, countA);
        assertEquals(1, countB);
    }
    /**
     * <b>Summary:</b> Test toArray with a pre-filled array.
     * <b>Expected Results:</b> Element at index 1 must be set to null if map size is 1.
     */
    @Test
    public void toArray_FilledArray() {
        map.put("1", "A");
        Object[] arg = new Object[]{"X", "Y", "Z"};
        Object[] res = map.keySet().toArray(arg);
        assertEquals("1", res[0]);
        assertNull(res[1]);
    }
    /**
     * <b>Summary:</b> Test toArray with incompatible runtime type.
     * <b>Expected Results:</b> ArrayStoreException is thrown.
     */
    @Test(expected = ArrayStoreException.class)
    public void toArray_WrongType() {
        map.put("1", "A");
        Integer[] wrong = new Integer[5];
        map.values().toArray(wrong);
    }
    /**
     * <b>Summary:</b> Verify array reallocation when provided space is insufficient.
     */
    @Test
    public void toArray_WithInsufficientSpace() {
        map.put("1", "A"); map.put("2", "B");
        Object[] smallArray = new Object[1];
        Object[] result = map.keySet().toArray(smallArray);
        assertEquals(2, result.length);
        assertNotSame(smallArray, result);
    }
    /**
     * <b>Summary:</b> Verify entry content in array converted from entrySet.
     */
    @Test
    public void toArray_EntrySet_Content() {
        map.put("K1", "V1");
        Object[] arr = map.entrySet().toArray();
        HMap.HEntry e = (HMap.HEntry) arr[0];
        assertEquals("K1", e.getKey());
        assertEquals("V1", e.getValue());
    }
    /**
     * <b>Summary:</b> Verify preservation of data in large provided arrays after null terminator.
     */
    @Test
    public void toArray_KeySet_ProvidedArrayTooLarge() {
        map.put("A", "1");
        Object[] large = new Object[5];
        large[2] = "KeepMe";
        Object[] result = map.keySet().toArray(large);
        assertSame(large, result);
        assertNull("Element after size must be null", result[1]);
        assertEquals("KeepMe", result[2]);
    }
    /**
     * <b>Summary:</b> Negative test for type mismatch in keySet array conversion.
     */
    @Test(expected = ArrayStoreException.class)
    public void toArray_WrongTypeArray() {
        map.put("A", "1");
        map.keySet().toArray(new Integer[1]);
    }
    /**
     * <b>Summary:</b> Verify that all keys are present in the converted array regardless of order.
     */
    @Test
    public void toArray_KeySet_CheckOrder() {
        map.put("A", "1"); map.put("B", "2");
        Object[] arr = map.keySet().toArray();
        assertTrue((arr[0].equals("A") && arr[1].equals("B")) || (arr[0].equals("B") && arr[1].equals("A")));
    }
    /**
     * <b>Summary:</b> Verify size consistency for values.toArray().
     */
    @Test
    public void toArray_Values_Size() {
        for(int i=0; i<10; i++) map.put("K"+i, "V"+i);
        assertEquals(10, map.values().toArray().length);
    }




    //Exceptions & stresstest
    /**
     * <b>Summary:</b> Verification of exception throwing for null map in putAll.
     * <b>Expected Results:</b> NullPointerException must be thrown when argument is null.
     */
    @Test(expected = NullPointerException.class)
    public void testPutAllNull() { map.putAll(null); }
    /**
     * <b>Summary:</b> Verification of exception throwing for null key in containsKey.
     * <b>Expected Results:</b> NullPointerException must be thrown as per HMap contract.
     */
    @Test(expected = NullPointerException.class)
    public void testContainsKeyNull() { map.containsKey(null); }
    /**
     * <b>Summary:</b> Verification of exception throwing for null value in containsValue.
     */
    @Test(expected = NullPointerException.class)
    public void testContainsValueNull() { map.containsValue(null); }
    /**
     * <b>Summary:</b> Verification of exception throwing for null key in get.
     */
    @Test(expected = NullPointerException.class)
    public void testGetNull() { map.get(null); }
    /**
     * <b>Summary:</b> Verification of exception throwing for null key in remove.
     */
    @Test(expected = NullPointerException.class)
    public void testRemoveNull() { map.remove(null); }
    /**
     * <b>Summary:</b> Test clear operation on an already empty map.
     * <b>Test Case Design:</b> Boundary test to ensure stability.
     * <b>Expected Results:</b> Size remains 0, no exceptions thrown.
     */
    @Test
    public void testClearEmpty() {
        map.clear();
        assertEquals(0, map.size());
    }
    /**
     * <b>Summary:</b> Verification of exception for null check in keySet.
     */
    @Test(expected = NullPointerException.class)
    public void keySet_contains_Null() { 
        map.keySet().contains(null); 
    }
    /**
     * <b>Summary:</b> Verification of exception for null removal in values.
     */
    @Test(expected = NullPointerException.class)
    public void values_remove_Null() { 
        map.values().remove(null); 
    }
    /**
     * <b>Summary:</b> Verification of exception for null check in entrySet.
     */
    @Test(expected = NullPointerException.class)
    public void entrySet_contains_Null() { 
        map.entrySet().contains(null); 
    }
    /**
     * <b>Summary:</b> Test illegal addition to values view.
     * <b>Expected Results:</b> UnsupportedOperationException.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void values_add_Unsupported() { 
        map.values().add("NewValue"); 
    }
    /**
     * <b>Summary:</b> Verification of exception for null removal collection in keySet.
     */
    @Test(expected = NullPointerException.class)
    public void testKeySet_removeAll_Null() {
        map.keySet().removeAll(null);
    }
    /**
     * <b>Summary:</b> Verification of exception for null containsAll in values.
     */
    @Test(expected = NullPointerException.class)
    public void testValues_containsAll_Null() {
        map.values().containsAll(null);
    }
    /**
     * <b>Summary:</b> Test entrySet.contains with an incompatible object type.
     * <b>Test Case Design:</b> Robustness test to ensure no ClassCastException is leaked.
     * <b>Expected Results:</b> Returns false.
     */
    @Test
    public void testEntrySet_contains_WrongType() {
        map.put("K", "V");
        assertFalse("EntrySet.contains(String) should be false, not exception", 
                      map.entrySet().contains("NotAnEntry"));
    }
    /**
     * <b>Summary:</b> Test get operation with a key of a different type than those present.
     * <b>Expected Results:</b> Returns null if the key is not found, even if type differs.
     */
    @Test
    public void testMap_get_MissingKeyType() {
        map.put(new Integer(1), "Val");
        assertNull("Getting with different type should return null", map.get("1"));
    }
    /**
     * <b>Summary:</b> Test put with null key.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void put_NullKey_ThrowsNPE() {
        map.put(null, "Value");
    }
    /**
     * <b>Summary:</b> Test containsKey with null argument.
     */
    @Test(expected = NullPointerException.class)
    public void containsKey_Null_ThrowsNPE() {
        map.containsKey(null);
    }
    /**
     * <b>Summary:</b> Test keySet.add compliance.
     * <b>Expected Results:</b> UnsupportedOperationException.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void exception_KeySet_Add() {
        map.keySet().add("NewKey");
    }
    /**
     * <b>Summary:</b> Test values.add compliance.
     * <b>Expected Results:</b> UnsupportedOperationException.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void exception_Values_Add() {
        map.values().add("NewValue");
    }
    /**
     * <b>Summary:</b> Test entrySet.addAll compliance.
     * <b>Expected Results:</b> UnsupportedOperationException.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void exception_EntrySet_AddAll() {
        HMap m2 = new MapAdapter();
        m2.put("K", "V");
        map.entrySet().addAll(m2.entrySet());
    }
    /**
     * <b>Summary:</b> Test put with null value.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void exception_Put_NullValue() {
        map.put("Key", null);
    }
    /**
     * <b>Summary:</b> Duplicate test for putAll null map.
     */
    @Test(expected = NullPointerException.class)
    public void exception_PutAll_NullMap() {
        map.putAll(null);
    }
    /**
     * <b>Summary:</b> Duplicate test for containsValue null.
     */
    @Test(expected = NullPointerException.class)
    public void exception_ContainsValue_Null() {
        map.containsValue(null);
    }
    /**
     * <b>Summary:</b> Duplicate test for entrySet contains null.
     */
    @Test(expected = NullPointerException.class)
    public void exception_EntrySet_Contains_Null() {
        map.entrySet().contains(null);
    }
    /**
     * <b>Summary:</b> Test iterator state machine: next beyond boundary.
     * <b>Expected Results:</b> NoSuchElementException.
     */
    @Test(expected = java.util.NoSuchElementException.class)
    public void exception_Iterator_NextBeyondEnd() {
        map.put("1", "A");
        HIterator it = map.keySet().iterator();
        it.next();
        it.next();
    }
    /**
     * <b>Summary:</b> Test iterator state machine: remove before next.
     * <b>Expected Results:</b> IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void exception_Iterator_RemoveBeforeNext() {
        map.put("1", "A");
        HIterator it = map.values().iterator();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test iterator state machine: double remove.
     * <b>Expected Results:</b> IllegalStateException.
     */
    @Test(expected = IllegalStateException.class)
    public void exception_Iterator_DoubleRemove() {
        map.put("1", "A");
        HIterator it = map.entrySet().iterator();
        it.next();
        it.remove();
        it.remove();
    }
    /**
     * <b>Summary:</b> Test keySet.containsAll with null argument.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void testException_KeySet_ContainsAll_Null() {
        map.keySet().containsAll(null);
    }
    /**
     * <b>Summary:</b> Test values.removeAll with null argument.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void exception_Values_RemoveAll_Null() {
        map.values().removeAll(null);
    }
    /**
     * <b>Summary:</b> Test entrySet.retainAll with null argument.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void exception_EntrySet_RetainAll_Null() {
        map.entrySet().retainAll(null);
    }
    /**
     * <b>Summary:</b> Test toArray with null target array.
     * <b>Expected Results:</b> NullPointerException.
     */
    @Test(expected = NullPointerException.class)
    public void exception_ToArray_NullArray() {
        map.keySet().toArray(null);
    }





    //Random, stresstests, combinated tests, cicle test etc...
    /**
     * <b>Summary:</b> Verification of basic key-value insertion for numeric keys.
     */
    @Test 
    public void sp1() { 
        map.put(0, "A"); 
        assertTrue(map.containsKey(0)); 
    }
    @Test 
    public void sp2() { 
        map.put(1, "B"); 
        assertTrue(map.containsKey(1)); 
    }
    @Test 
    public void sp3() { 
        map.put(2, "C"); 
        assertTrue(map.containsKey(2)); 
    }
    @Test 
    public void sp4() { 
        map.put(3, "D"); 
        assertTrue(map.containsKey(3)); 
    }
    @Test 
    public void sp5() { 
        map.put(4, "E"); 
        assertTrue(map.containsKey(4)); 
    }
    /**
     * <b>Summary:</b> Simple removal verification.
     */
    @Test 
    public void pr1() { 
        map.put(0, "A"); 
        map.remove(0); 
        assertFalse(map.containsKey(0)); 
    }
    @Test 
    public void pr2() { 
        map.put(1, "B"); 
        map.remove(1); 
        assertFalse(map.containsKey(1)); 
    }
    @Test 
    public void pr3() { 
        map.put(2, "C"); 
        map.remove(2); 
        assertFalse(map.containsKey(2)); 
    }
    /**
     * <b>Summary:</b> Test overwriting a value for an existing key.
     */
    @Test
    public void nt1() { 
        map.put("T1","V"); 
        map.put("T1","V2"); 
        assertEquals("V2", map.get("T1")); 
    }
    /**
     * <b>Summary:</b> Test retrieval after removal.
     */
    @Test 
    public void nt2() { 
        map.put("T2","V"); 
        map.remove("T2"); 
        assertNull(map.get("T2")); 
    }
    /**
     * <b>Summary:</b> Verify value presence in the values collection.
     */
    @Test 
    public void nt3() { 
        map.put("T3","V"); 
        assertTrue(map.values().contains("V"));
    }
    /**
     * <b>Summary:</b> Verify keySet size after map clear.
     */
    @Test 
    public void nt4() { 
        map.put("T4","V"); 
        map.clear(); 
        assertEquals(0, map.keySet().size()); 
    }
    /**
     * <b>Summary:</b> Verify that duplicate values are allowed and tracked.
     */
    @Test 
    public void nt5() { 
        map.put("T5","V"); 
        map.put("T6","V"); 
        assertEquals(2, map.values().size()); 
    }
    /**
     * <b>Summary:</b> Verify entrySet iterator behavior.
     */
    @Test 
    public void nt6() { 
        map.put("T7","V"); 
        assertTrue(map.entrySet().iterator().hasNext()); 
    }
    /**
     * <b>Summary:</b> Bulk size check.
     */
    @Test 
    public void nt7() { 
        map.put("T8","V"); 
        map.put("T9","V"); 
        map.put("T10","V"); 
        assertEquals(3, map.size()); 
    }
    /**
     * <b>Summary:</b> Test map removal via keySet view.
     */
    @Test 
    public void nt8() { 
        map.put("T11","V"); 
        map.keySet().remove("T11"); 
        assertTrue(map.isEmpty()); 
    }
    /**
     * <b>Summary:</b> Test map removal via values view.
     */
    @Test 
    public void nt9() { 
        map.put("T12","V"); 
        map.values().remove("V"); 
        assertTrue(map.isEmpty()); 
    }
    /**
     * <b>Summary:</b> Test map clear via keySet view.
     */
    @Test 
    public void nt10() { 
        map.put("T13","V"); 
        map.put("T14","V2"); 
        map.keySet().clear(); 
        assertEquals(0, map.size()); 
    }
    /**
     * <b>Summary:</b> Basic put and size check.
     */
    @Test 
    public void put1() { 
        map.put("K1", "V1");
        assertEquals(1, map.size()); 
    }
    @Test 
    public void put2() { 
        map.put("K2", "V2"); 
        assertEquals(1, map.size()); 
    }
    /**
     * <b>Summary:</b> Basic get check.
     */
    @Test 
    public void get1() { 
        map.put("G1", "V"); 
        assertEquals("V", map.get("G1")); 
    }
    @Test 
    public void get2() { 
        map.put("G2", "V"); 
        assertEquals("V", map.get("G2")); 
    }
    /**
     * <b>Summary:</b> Basic removal check.
     */
    @Test 
    public void remove1() { 
        map.put("R1", "V"); 
        map.remove("R1"); 
        assertTrue(map.isEmpty()); 
    }
    @Test 
    public void remove2() { 
        map.put("R2", "V"); 
        map.remove("R2"); 
        assertTrue(map.isEmpty()); 
    }
    /**
     * <b>Summary:</b> Test a sequence of put, remove, and re-insertion of the same key.
     * <b>Test Case Design:</b> Structural test for slot reuse or logic persistence.
     */
    @Test
    public void putRemovePut() {
        map.put("K", "V1");
        map.remove("K");
        map.put("K", "V2");
        assertEquals(1, map.size());
        assertEquals("V2", map.get("K"));
    }
    /**
     * <b>Summary:</b> Test multiple clear and fill cycles.
     * <b>Test Case Design:</b> Stress test to ensure size and state are reset correctly every time.
     */
    @Test
    public void clearFillClear() {
        map.put("A", "B");
        map.clear();
        for(int i=0; i<10; i++) map.put(i, i);
        map.clear();
        assertTrue(map.isEmpty());
    }
    /**
     * <b>Summary:</b> Verify consistency between views after iterator removal.
     */
    @Test
    public void remove_VerifyValues() {
        map.put("K", "V");
        HIterator it = map.keySet().iterator();
        it.next();
        it.remove();
        assertFalse("Value view must be empty too", map.values().contains("V"));
    }
    /**
     * <b>Summary:</b> Simple single sequence iterator check.
     */
    @Test public void singleSequence() {
        map.put("K", "V");
        HIterator it = map.keySet().iterator();
        assertTrue(it.hasNext());
        it.next();
        assertFalse(it.hasNext());
    }
    /**
     * <b>Summary:</b> Verify that putting a duplicate key does not increase size.
     */
    @Test 
    public void putDuplicateKey() { 
        map.put("1","1"); 
        map.put("1","1"); 
        assertEquals(1, map.size()); 
    }
    @Test 
    public void removeOnlyKey() { 
        map.put("1","1"); 
        map.remove("1"); 
        assertTrue(map.isEmpty()); 
    }
    @Test 
    public void clearAll() { 
        map.put("1","1"); 
        map.put("2","2"); 
        map.clear(); 
        assertEquals(0, map.size()); 
    }
    @Test 
    public void containsKey() { 
        map.put("1","1"); 
        assertTrue(map.containsKey("1")); 
    }
    @Test 
    public void containsValue() { 
        map.put("1","1"); 
        assertTrue(map.containsValue("1")); 
    }
    /**
     * <b>Summary:</b> Verification of Object-type value retrieval.
     */
    @Test 
    public void getValue() { 
        map.put("A", new Integer(1)); 
        assertEquals(new Integer(1), map.get("A")); 
    }
    /**
     * <b>Summary:</b> Test map support for non-string keys.
     */
    @Test 
    public void containsNonStringKeys() { 
        map.put(new Double(1.0), "D"); 
        assertTrue(map.containsKey(new Double(1.0))); 
    }
    /**
     * <b>Summary:</b> Verify entrySet array length.
     */
    @Test 
    public void entrySet_All() { 
        map.put("1","A"); 
        map.put("2","B"); 
        assertEquals(2, map.entrySet().toArray().length); 
    }
    /**
     * <b>Summary:</b> Verify map size after keySet removal.
     */
    @Test 
    public void keySetRemove() { 
        map.put("1","A"); 
        map.put("2","B"); 
        map.put("3","C"); 
        map.keySet().remove("2"); 
        assertEquals(2, map.size()); 
    }
    /**
     * <b>Summary:</b> Verify map size after values removal.
     */
    @Test 
    public void valuesRemove() { 
        map.put("1","A"); 
        map.put("2","B"); 
        map.put("3","C"); 
        map.values().remove("B"); 
        assertEquals(2, map.size()); 
    }
    /**
     * <b>Summary:</b> Stress test with 100 elements.
     */
    @Test
    public void put100Elements() {
        for (int i = 0; i < 100; i++) {
            map.put("Key" + i, "Val" + i);
        }
        assertEquals(100, map.size());
    }
    /**
     * <b>Summary:</b> Test removal in reverse order of insertion.
     */
    @Test
    public void removeReverse() {
        for (int i = 0; i < 50; i++) map.put("K" + i, "V" + i);
        for (int i = 49; i >= 0; i--) map.remove("K" + i);
        assertTrue(map.isEmpty());
    }
    /**
     * <b>Summary:</b> Clear map via keySet.
     */
    @Test
    public void keySetClear() {
        for (int i = 0; i < 30; i++) map.put(new Integer(i), "V");
        map.keySet().clear();
        assertEquals(0, map.size());
    }
    /**
     * <b>Summary:</b> Verify putAll consistency for bulk data.
     */
    @Test
    public void putAll_Consistency() {
        HMap m2 = new MapAdapter();
        for(int i=0; i<50; i++) m2.put("Key"+i, "Val"+i);
        map.putAll(m2);
        assertEquals(50, map.size());
        assertTrue(map.keySet().containsAll(m2.keySet()));
    }
    /**
     * <b>Summary:</b> Verify values array content consistency.
     */
    @Test
    public void values_ToArray_Consistency() {
        for(int i=0; i<30; i++) map.put(i, "V");
        Object[] arr = map.values().toArray();
        assertEquals(30, arr.length);
        for(int i=0; i<30; i++) assertEquals("V", arr[i]);
    }
    /**
     * <b>Summary:</b> Verify that Entry.setValue updates the underlying map during iteration.
     */
    @Test
    public void entrySet_Iterator_SetValue() {
        for(int i=0; i<20; i++) map.put("K"+i, "Old");
        HIterator it = map.entrySet().iterator();
        while(it.hasNext()) {
            HMap.HEntry e = (HMap.HEntry) it.next();
            e.setValue("New");
        }
        assertFalse(map.containsValue("Old"));
        assertEquals(20, map.size());

    }
    /**
     * <b>Summary:</b> Test keySet.retainAll with no matching elements.
     */
    @Test
    public void retainAll_KeySet_NoMatch() {
        map.put("A", "1");
        HMap m2 = new MapAdapter();
        m2.put("B", "2");
        map.keySet().retainAll(m2.keySet());
        assertTrue(map.isEmpty());
    }
    /**
     * <b>Summary:</b> Test remove with a key of the wrong type.
     */
    @Test
    public void remove_WrongType() {
        map.put("1", "A");
        assertNull(map.remove(new Integer(100)));
    }
    /**
     * <b>Summary:</b> Test entrySet.contains with an incompatible type.
     */
    @Test
    public void entrySet_Contains_WrongType() {
        map.put("K", "V");
        assertFalse(map.entrySet().contains("NotAnEntry"));
    }
    /**
     * <b>Summary:</b> Test values.retainAll with a subset of values.
     */
    @Test
    public void retainAll_Values_SubSet() {
        map.put("1", "A"); map.put("2", "B"); map.put("3", "C");
        HMap m2 = new MapAdapter();
        m2.put("X", "A"); m2.put("Y", "C");
        map.values().retainAll(m2.values());
        assertEquals(2, map.size());
        assertFalse(map.containsKey("2"));
    }
    /**
     * <b>Summary:</b> Test partial removal via entrySet.removeAll.
     */
    @Test
    public void removeAll_EntrySet_Partial() {
        map.put("1", "A"); map.put("2", "B");
        HSet target = new MapAdapter().entrySet();
        HMap temp = new MapAdapter();
        temp.put("1", "A");
        temp.put("2", "WRONG"); 
        map.entrySet().removeAll(temp.entrySet());
        assertEquals(1, map.size());
        assertTrue(map.containsKey("2"));
    }
    /**
     * <b>Summary:</b> Test map support for using another Map as a key.
     * <b>Test Case Design:</b> Structural test for complex object handling.
     */
    @Test
    public void complexKeys_MapAsKey() {
        HMap innerMap = new MapAdapter();
        innerMap.put("InnerKey", "InnerVal");
        map.put(innerMap, "TopValue");
        
        assertTrue("Map should be able to find a key that is another Map", map.containsKey(innerMap));
        assertEquals("TopValue", map.get(innerMap));
    }
    /**
     * <b>Summary:</b> Test map support for complex objects (Vector) as values.
     */
    @Test
    public void complexValues_VectorAsValue() {
        java.util.Vector v = new java.util.Vector();
        v.addElement("A");
        map.put("Key", v);
        assertSame("Should retrieve the exact same instance", v, map.get("Key"));
    }
    /**
     * <b>Summary:</b> Confirm that overwriting doesn't change map size.
     */
    @Test
    public void put_OverWrite_SizeUnchanged() {
        map.put("Key", "V1");
        map.put("Key", "V2");
        assertEquals(1, map.size());
        assertEquals("V2", map.get("Key"));
    }
    /**
     * <b>Summary:</b> Cross-view removal check (keySet -> values).
     */
    @Test
    public void keySetRemove_ReflectsInValues() {
        map.put("A", "1");
        map.keySet().remove("A");
        assertFalse("Value should be gone from values() too", map.values().contains("1"));
    }
    /**
     * <b>Summary:</b> Cross-view clear check (entrySet -> all).
     */
    @Test
    public void entrySetClear_ReflectsInAll() {
        map.put("A", "1"); map.put("B", "2");
        map.entrySet().clear();
        assertTrue("Map must be empty", map.isEmpty());
        assertEquals("KeySet must be empty", 0, map.keySet().size());
    }
    /**
     * <b>Summary:</b> Verify that values().remove() only removes one mapping if multiple keys have the same value.
     */
    @Test
    public void valuesRemove_DeletesOnlyOneOccurrence() {
        map.put("A", "X");
        map.put("B", "X");
        map.values().remove("X");
        assertEquals("Map should still have one element", 1, map.size());
    }
    /**
     * <b>Summary:</b> Verify that entrySet.remove() validates both key and value.
     */
    @Test
    public void entrySetRemove_ChecksKeynValue() {
        map.put("A", "1");
        HMap temp = new MapAdapter();
        temp.put("A", "WRONG");
        HMap.HEntry fakeEntry = (HMap.HEntry) temp.entrySet().iterator().next();
        
        assertFalse("Should not remove entry with wrong value", map.entrySet().remove(fakeEntry));
        assertEquals(1, map.size());
    }
    /**
     * <b>Summary:</b> Comprehensive cycle of massive operations.
     * <b>Test Case Design:</b> Stress test involving insertion, view size checks, partial removal, and final clear.
     */
    @Test
    public void testMassiveOperationsCycle() {
        for (int i = 0; i < 100; i++) {
            map.put(new Integer(i), "Val" + i);
            assertTrue(map.containsKey(new Integer(i)));
        }
        
        HSet keys = map.keySet();
        HCollection values = map.values();
        HSet entries = map.entrySet();
        assertEquals(100, keys.size());
        assertEquals(100, values.size());
        assertEquals(100, entries.size());

        for (int i = 0; i < 50; i++) {
            keys.remove(new Integer(i));
        }
        assertEquals("Map size after keySet removals", 50, map.size());
        
        map.clear();
        assertTrue(map.isEmpty());
        assertEquals(0, keys.size());
    }



    

}