import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Iterator;


public class DictionaryTest {
    // Do not modify this function. All your tests should use newDictionary() to generate the dictionary reference.
    public Dictionary<Integer,String> newDictionary() {
        return new LinkedListDictionary<Integer,String>();
    }
    @Test
    void testEmptyFind(){
        Dictionary<Integer,String> dict = newDictionary();
        assertNull(dict.find(3),"Incorrect empty find behavior");
    }
    @Test
    void testSingleFind(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertEquals("three",dict.find(3),"Incorrect single element find behavior");
    }
    @Test
    void testSingleDelete(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertTrue(dict.delete(3));
        assertNull(dict.find(3),"Incorrect single element delete behavior");
    }
    @Test
    void testIteratorSingle(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        Iterator<Integer> iter = dict.iterator();
        assertTrue(iter.hasNext(), "Incorrect single element hasNext Iterator behavior");
        assertEquals(3,iter.next(), "Incorrect single element iterator behavior");
        assertFalse(iter.hasNext(), "Incorrect emptied hasNext Iterator behavior");
    }
    //Written HW2 Tests
    @Test
    void testEmptygetSize(){
        Dictionary<Integer,String> dict = newDictionary();
        assertEquals(0, dict.getSize());
    }
    @Test
    void testSinglegetSize(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertEquals(1, dict.getSize());
    }
    @Test
    void testManygetSize(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(1,"one");
        dict.insert(2,"two");
        dict.insert(3,"three");
        assertEquals(3, dict.getSize());
    }
    @Test
    void testSingleInsert(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        assertEquals(1, dict.getSize());
        assertEquals("three",dict.find(3),"Incorrect single element find behavior"); //Check for entry in dictionary
    }
    @Test
    void testManyInsert(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(4,"four");
        dict.insert(5,"five");
        assertEquals(3, dict.getSize());
        assertEquals("three",dict.find(3),"Incorrect multiple element find behavior");
    }
    @Test
    void testManyDelete(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(4,"four");
        dict.insert(5,"five");
        assertTrue(dict.delete(3));
        assertTrue(dict.delete(4));
        assertNull(dict.find(3),"Incorrect element delete behavior"); //Check that entry is not in dictionary
        assertNull(dict.find(4),"Incorrect element delete behavior"); //Check that entry is not in dictionary
    }
    @Test
    void testManyFind(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(4,"four");
        dict.insert(5,"five");
        assertEquals("three",dict.find(3),"Incorrect element find behavior");
        assertEquals("four",dict.find(4),"Incorrect element find behavior");
        assertEquals("five",dict.find(5),"Incorrect element find behavior");

    }
    @Test
    void testManyIterator(){
        Dictionary<Integer,String> dict = newDictionary();
        dict.insert(3,"three");
        dict.insert(4,"four");
        dict.insert(5,"five");
        Iterator<Integer> iter = dict.iterator();
        assertTrue(iter.hasNext(), "Incorrect element hasNext Iterator behavior"); //Check theres elements
        assertEquals(3,iter.next(), "Incorrect element iterator behavior");//Check that 3 is the first
        iter.next();
        assertEquals(5,iter.next(), "Incorrect element iterator behavior"); //Check if 5 is in the list
        assertFalse(iter.hasNext(), "Incorrect emptied hasNext Iterator behavior");//Check 5 is the last elements

    }

}

