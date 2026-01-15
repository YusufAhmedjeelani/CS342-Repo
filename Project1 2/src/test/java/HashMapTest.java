import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashMapTest extends DictionaryTest{
    @Override
    public ProjOneDictionary<Integer, String> newDictionary() {
        return new HashMapDict<Integer,String>();
    }

    //GetSize
    @Test
    public void GetSizeAfterInsert() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = newDictionary();
        dict.insert(1, "One");
        assertEquals(1, dict.getSize(), "After inserting one element size should be one.");
        dict.insert(2, "Two");
        assertEquals(2, dict.getSize(), "After inserting two elements size should be two.");
    }

    @Test
    public void GetSizeWithSameInsert() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = newDictionary();
        dict.insert(1, "One");
        dict.insert(1, "New One"); // Trying to insert a duplicate key
        assertEquals(1, dict.getSize(), "After deleting duplicate key size should be one");
    }

    @Test
    public void GetSizeAfterDelete() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = newDictionary();
        dict.insert(1, "One");
        dict.insert(2, "Two");
        dict.delete(1);
        assertEquals(1, dict.getSize(), "Size should be one after deleting one element");
    }

    @Test
    public void GetSizeAfterFailedDelete() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = newDictionary();
        dict.insert(1, "One");
        boolean deleteResult = dict.delete(2); // Trying to delete key that does not exist
        assertFalse(deleteResult, "It should return false after trying to delete key that does not exist");
        assertEquals(1, dict.getSize(), "The size should stay the same after deleting key that does not exist");
    }

    //Insert
    @Test
    public void InsertionOfNewKeyValuePairs() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        assertFalse(dict.insert(1, "One"), "Inserting new key should return false.");
        assertEquals("One", dict.find(1), "The value for the key 1 should be One.");
        assertEquals(1, dict.getSize(), "Size should be 1.");
    }

    @Test
    public void ReplaceValueOfExistingKey() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(1, "One");
        assertTrue(dict.insert(1, "Uno"), "Replacing value for existing key should return true.");
        assertEquals("Uno", dict.find(1), "The value for key 1 should be updated to Uno.");
        assertEquals(1, dict.getSize(), "Size should stay the same");
    }

    //Find
    @Test
    public void FindValueOfExistingKey() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(1, "One");
        assertEquals("One", dict.find(1), "Should find the value One for key 1.");
    }

    @Test
    public void KeyDoesNotExist() throws NullValueException { //Finds value of a key does not exist
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(2, "Two");
        assertNull(dict.find(1), "Should not find any value for key that does not exist.");
    }

    @Test
    public void FinValueAfterResizing() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        // Assuming initial capacity is 10, insert enough elements to cause a resize
        for (int i = 0; i < 11; i++) {
            dict.insert(i, "Value:" + i);
        }
        assertEquals("Value:2", dict.find(2), "Should find the value Value:2 for key 2 after resizing.");
    }

    @Test
    public void FindValueForDeletedKey() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(3, "Three");
        assertTrue(dict.delete(3), "Deleting the key should return true.");
        assertNull(dict.find(3), "Should not find any value for a deleted key.");
    }

    //Delete
    @Test
    public void DeletingExistingKey() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(1, "One");
        assertTrue(dict.delete(1), "Deleting a key that exists should return true.");
        assertNull(dict.find(1), "Key should not be found since it was deleted.");
    }

    @Test
    public void DeletingNonExistingKey() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(2, "Two");
        assertFalse(dict.delete(1), "Deleting key that does not exist should return false");
    }

    @Test
    public void DictionarySizeAfterDelete() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(1, "One");
        dict.insert(2, "Two");
        dict.delete(1);
        assertEquals(1, dict.getSize(), "Size should decrease by one after delete is called.");
    }

    @Test
    public void DeleteAfterResize() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        // Assuming initial capacity is 10, insert enough elements to cause a resize
        for (int i = 0; i < 11; i++) {
            dict.insert(i, "Value" + i);
        }
        assertTrue(dict.delete(10), "Still should be able to delete a key after resizing.");
        assertNull(dict.find(10), "Deleted key after resizing should not be found.");
    }

    //Iterate
    @Test
    public void IterationOverElements() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        Set<Integer> insertedKeys = new HashSet<>();
        for (int i = 0; i < 5; i++) {
            dict.insert(i, "Value" + i);
            insertedKeys.add(i);
        }
        Iterator<Integer> iter = dict.iterator();
        Set<Integer> iter_keys = new HashSet<>();
        while (iter.hasNext()) {
            iter_keys.add(iter.next());
        }
        assertEquals(insertedKeys, iter_keys, "It should traverse all inserted elements.");
    }

    @Test
    public void IterationSkipsDeletedElements() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        dict.insert(1, "One");
        dict.insert(2, "Two");
        dict.delete(1);
        Iterator<Integer> iter = dict.iterator();
        assertTrue(iter.hasNext(), "It should have elements to iterate over.");
        assertEquals(Integer.valueOf(2), iter.next(), "It should skip deleted elements.");
        assertFalse(iter.hasNext(), "It should have no more elements after the valid one.");
    }

    @Test
    public void IterationWithEmptyHashMap() {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        Iterator<Integer> iter = dict.iterator();
        assertFalse(iter.hasNext(), "It should not have any elements to iterate over in an empty hash map.");
    }

    @Test
    public void IterationAfterResizing() throws NullValueException {
        ProjOneDictionary<Integer, String> dict = new HashMapDict<>();
        for (int i = 0; i < 6; i++) {
            dict.insert(i, "Value" + i);
        }
        Iterator<Integer> iter = dict.iterator();
        int count = 0;
        while (iter.hasNext()) {
            iter.next();
            count++;
        }
        assertEquals(6, count, "It should correctly traverse all elements after resizing.");
    }
}