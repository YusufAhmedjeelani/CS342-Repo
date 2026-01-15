import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

public abstract class DictionaryTest {
    public abstract ProjOneDictionary<Integer,String> newDictionary();

    @Test
    public void testSize(){
        ProjOneDictionary<Integer, String> dict = newDictionary();
        assertEquals(0,dict.getSize());
    }

    @Test
    public void testNullValue(){
        ProjOneDictionary<Integer, String> dict = newDictionary();
        try{
            dict.insert(0,null);
            fail();
        } catch (NullValueException e){
            return;
        }
    }
    @Test
    void testEmptyFind(){
        ProjOneDictionary<Integer,String> dict = newDictionary();
        assertNull(dict.find(3),"Incorrect empty find behavior");
    }
    @Test
    void testSingleFind() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertEquals("three",dict.find(3),"Incorrect single element find behavior");
    }
    @Test
    void testSingleDelete() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertTrue(dict.delete(3));
        assertNull(dict.find(3),"Incorrect single element delete behavior");
    }
    @Test
    void testIteratorSingle() throws NullValueException{
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        Iterator<Integer> iter = dict.iterator();
        assertTrue(iter.hasNext(), "Incorrect single element hasNext Iterator behavior");
        assertEquals(3,iter.next(), "Incorrect single element iterator behavior");
        assertFalse(iter.hasNext(), "Incorrect emptied hasNext Iterator behavior");
    }
    @Test
    void testEmptyInsertion() throws NullValueException{ //Makes sure that if you enter key and value together that it works correctly
        ProjOneDictionary<Integer, String> dict = newDictionary();
        dict.insert(1, "one");
        assertEquals("one", dict.find(1), "Value returned was wrong after being put into the dictionary");
    }
    @Test
    void testEmptyIterator() throws NullValueException{ //Makes sure iterator works properly on empty dictionary
        ProjOneDictionary<Integer,String> dict = newDictionary();
        Iterator<Integer> iteration = dict.iterator();
        assertFalse(iteration.hasNext(), "There should not be a next element in a empty dictionary");
    }
    @Test
    void testEmptyDelete() throws NullValueException { //Make sure that you if you delete a key from a dictionary that empty that it will return false
        ProjOneDictionary<Integer, String> dict = newDictionary();
        assertFalse(dict.delete(23), "Should have returned false if empty");
    }
    @Test
    void testSingleIterator() throws NullValueException { //Testing for single element
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(1, "one");
        Iterator<Integer> iteration = dict.iterator();
        assertTrue(iteration.hasNext(), "There should be a next element");
    }
    @Test
    void testSingleIteratorTwo() throws NullValueException { //Testing for single element
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(14, "fourteen");
        Iterator<Integer> iteration = dict.iterator();
        assertEquals(14, iteration.next(), "It should return the correct key");
    }
    @Test
    void testFindingMultiple() throws NullValueException { //Make sure finding the right key will return all the correct values
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(20, "twenty");
        dict.insert(23, "twenty-three");
        dict.insert(3, "three");
        dict.insert(10, "ten");
        dict.insert(5, "five");
        assertEquals("twenty", dict.find(20));
        assertEquals("twenty-three", dict.find(23));
        assertEquals("three", dict.find(3));
        assertEquals("five", dict.find(5));
        assertEquals("ten", dict.find(10));
    }
    @Test
    void testManyIterator() throws NullValueException { //Makes sure that the iterator works correctly with multiple elements in dictionary
        ProjOneDictionary<Integer,String> dict = newDictionary();
        dict.insert(10, "ten");
        dict.insert(40, "fourty");
        dict.insert(30, "thirty");
        dict.insert(20, "twenty");
        Iterator<Integer> iteration = dict.iterator();
        assertTrue(iteration.hasNext());
        assertEquals(10, iteration.next());
        assertTrue(iteration.hasNext());
        assertEquals(40, iteration.next());
        assertTrue(iteration.hasNext());
        assertEquals(30, iteration.next());
        assertTrue(iteration.hasNext());
        assertEquals(20, iteration.next());
        assertFalse(iteration.hasNext());
    }
}