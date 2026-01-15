import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

public class BSTTest extends DictionaryTest {

    @Override
    public ProjOneDictionary<Integer, String> newDictionary() {
        return new BinarySearchTreeDict<>();
    }
    //GetSize
    @Test
    public void GetSizeEmptyTree() {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        assertEquals(0, dictionary.getSize(), "Size of tree should be 0 since its empty");
    }

    @Test
    public void GetSizeOneNode() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(5, "Five");
        assertEquals(1, dictionary.getSize(), "Size should be 1 because tree has one node");
    }

    @Test
    public void GetSizeManyNodes() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(5, "Five");
        dictionary.insert(3, "Three");
        dictionary.insert(8, "Eight");
        dictionary.insert(2, "Two");
        dictionary.insert(7, "Seven");
        assertEquals(5, dictionary.getSize(), "Size should be 5 after inserting 5 nodes");
    }
    //Find
    @Test
    public void FindEmptyTree() {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        assertNull(dictionary.find(5), "Should return null for an empty tree");
    }

    @Test
    public void FindSingleNode() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(4, "four");
        assertEquals("four", dictionary.find(4), "Should return the value of only node");
    }

    @Test
    public void FindMultipleNodes() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(25, "Twenty-Five");
        dictionary.insert(3, "Three");
        dictionary.insert(8, "Eight");
        dictionary.insert(22, "Twenty-Two");
        dictionary.insert(7, "Seven");
        assertEquals("Seven", dictionary.find(7), "Should find the correct value for an existing key");
        assertNull(dictionary.find(43), "Should return null for a key that is not inside tree");
    }
    //Delete
    @Test
    public void DeleteEmptyTree() {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        assertFalse(dictionary.delete(3), "Should return false since you cannot delete empty tree");
    }

    @Test
    public void DeleteSingleNode() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(5, "Five");
        assertTrue(dictionary.delete(5), "Return true for delete on a single node tree");
        assertNull(dictionary.find(5), "Should not find the key after it has been deleted");
    }

    @Test
    public void DeleteMultipleNodes() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(1, "One");
        dictionary.insert(3, "Three");
        dictionary.insert(5, "Five");
        dictionary.insert(2, "Two");
        dictionary.insert(7, "Seven");
        assertTrue(dictionary.delete(3), "Should return true since key is in the tree");
        assertNull(dictionary.find(3), "Should not find the deleted key after deletion");
        assertTrue(dictionary.delete(7));
        assertNull(dictionary.find(7));
        assertTrue(dictionary.delete(5));
        assertNull(dictionary.find(5));
    }
    //Iterator
    @Test
    public void IteratorEmptyTree() {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        Iterator<Integer> iter = dictionary.iterator();
        assertFalse(iter.hasNext(), "It should not have next element for an empty tree");
    }

    @Test
    public void IteratorSingleNode() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(5, "Five");
        Iterator<Integer> iter = dictionary.iterator();
        assertTrue(iter.hasNext(), "It should have next element for a tree with one node");
        assertEquals(5, iter.next(), "It should return the key of the only node in the tree");
        assertFalse(iter.hasNext(), "It should not have next element after traversing all nodes");
    }

    public void IteratorMultipleNodes() throws NullValueException {
        ProjOneDictionary<Integer, String> dictionary = newDictionary();
        dictionary.insert(5, "Five");
        dictionary.insert(3, "Three");
        dictionary.insert(8, "Eight");
        dictionary.insert(2, "Two");
        dictionary.insert(7, "Seven");

        Iterator<Integer> iter = dictionary.iterator();
        assertTrue(iter.hasNext(), "It should have element you can traverse for a tree with multiple nodes");
        assertEquals(5, iter.next(), "Iterator should return the keys in the same order it traverses");
        assertEquals(3, iter.next());
        assertEquals(8, iter.next());
        assertEquals(2, iter.next());
        assertEquals(7, iter.next());
        assertFalse(iter.hasNext());
    }

    @Test
    void DeleteMultipleElements() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(4,"four");
        dict.insert(5,"five");
        assertTrue(dict.delete(3));
        assertTrue(dict.delete(4));
        assertNull(dict.find(3),"Check that entry is not in dictionary");
        assertNull(dict.find(4));
    }

    @Test
    void FindMultipleElements() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(44,"fourty-four");
        dict.insert(5,"five");
        assertEquals("three",dict.find(3),"Incorrect find behavior");
        assertEquals("fourty-four",dict.find(44));
        assertEquals("five",dict.find(5));
    }

    //Insert
    @Test
    void InsertOne() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(1,"one");
        assertEquals(1, dict.getSize());
        assertEquals("one",dict.find(1));
    }

    @Test
    void InsertMany() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(13,"thirteen");
        dict.insert(4,"four");
        dict.insert(5,"five");
        assertEquals(3, dict.getSize());
        assertEquals("thirteen",dict.find(13));
    }
}