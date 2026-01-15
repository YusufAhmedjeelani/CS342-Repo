import java.util.Iterator;

public class HashMapDict<K,V> implements ProjOneDictionary<K,V> {

    private Entry<K, V>[] Array; //The Array that stores the hash map
    private int size; //The # of key value pairs
    public int capacity = 10; // The # of pairs we can hold MAX
    public HashMapDict(){
        Array = new Entry[capacity]; //Create the hash map array with the size of 10
        size = 0; //Set size
    }
    private static class Entry<K, V> {
        K key;
        V value;
        boolean isDeleted; // This flag helps to manage deleted entries during linear probing.
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.isDeleted = false;
        }
    }
    private void Arrayresize() {
        //write resize
        Entry<K, V>[] oldTable = Array; // Save the old table
        Array = new Entry[oldTable.length * 2]; // Double the size of the table
        capacity = oldTable.length * 2; // Update the capacity to reflect the new size
        int oldSize = size; // Temporarily hold the old size
        size = 0; // Reset size before re-adding entries

        for (Entry<K, V> entry : oldTable) {
            if (entry != null && !entry.isDeleted) {
                int index = Math.abs(entry.key.hashCode()) % Array.length; // Manually calculate the index for each entry based on the new array size
                while (Array[index] != null) {
                    index = (index + 1) % Array.length; // Linear probing
                }
                Array[index] = entry; // Place the rehashed entry in the new table
                size++; // Increment size for each successfully re-added entry
            }//Check if pairs exist in spot
        }//Iterate thru all key value pair
    }
    @Override
    public boolean insert(K key, V value) throws NullValueException {
        if (value == null) {
            throw new NullValueException();
        }//check null val

        else if((size + 1) > (Array.length / 2 )){
            Arrayresize();
        }//Checks if # of key Values is greater than double of Array Capacity

        int index = Math.abs(key.hashCode()) % Array.length;
        while (Array[index] != null && !Array[index].isDeleted) {
            if (Array[index].key.equals(key)) {
                // Replace existing key value
                Array[index].value = value;
                return true; //value already existed
            }//Checks if key EXISTS in hashmap and UPDATES value
            index = (index + 1) % Array.length; // Linear probing for next open slot
        }//Gpes until finding an open slot
        //Found an open slot BUT entry doesnt exits
        Array[index] = new Entry<>(key, value); //Add the key value pair
        size++; //Size
        return false; //The value didnt exist until we added it
    }//End insert

    @Override
    public V find(K key) {
        int index = Math.abs(key.hashCode()) % Array.length; // Grabs the index from key with hash code
        while (Array[index] != null) {
            if (!Array[index].isDeleted && Array[index].key.equals(key)) {
                return Array[index].value;
            }//Check if the keys match and value exists
            //If deleted, key might change
            //TEST DELETING THEN READDING WITH A DIFFERENT KEY
            index = (index + 1) % Array.length; // Linear probing
        } //Go thru until key is either found or collision
        return null; // Not found
    }//End find

    @Override
    public boolean delete(K key) {
        int index = Math.abs(key.hashCode()) % Array.length;
        while (Array[index] != null) {
            if (!Array[index].isDeleted && Array[index].key.equals(key)) {
                Array[index].isDeleted = true;
                size--;
                return true;
            }//Check for if value is  already deleted and matching key
            index = (index + 1) % Array.length; // Linear probing
        } //Loop until open spot
        return false;
    }//End delete

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public Iterator<K> iterator() {
        return new HashMapDictIterator();//Call helper function
    }

    private class HashMapDictIterator implements Iterator<K> {
        private int currentIndex = 0;

        public HashMapDictIterator() {
            advanceIndex();
        }// Find the first valid entry to start with.

        @Override
        public boolean hasNext() {
            return currentIndex < Array.length;
        }//Checks if there are more elements to iterate over

        @Override
        public K next() {
            if (!hasNext()) {return null;}//No next value
            K key = Array[currentIndex].key; //Grab the key
            currentIndex++;
            advanceIndex(); // Move to the next valid entry for the next call to next().
            return key;
        }//returns next key

        private void advanceIndex() {
            while (currentIndex < Array.length && (Array[currentIndex] == null || Array[currentIndex].isDeleted)) {
                currentIndex++;
            }//Loop until entry is found or end of array
        }//Skips any null or empty spots in the hash map
    }//ANON CLASS TO HELP US RETURN ITER OBJECT
}
