import java.util.Iterator;
//CS342 Project 1
//Yusuf Ahmedjeelani UIN: 651422527
//Usman Asghar UIN: 664897605
public class BinarySearchTreeDict<K extends Comparable<K>,V> implements ProjOneDictionary<K,V> {

    private Node<K, V> root;
    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;
        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }//Our node template
    @Override
    public boolean insert(K key, V value) throws NullValueException {
        // Check if the value is null
        if (value == null) {
            throw new NullValueException();
        }//Check if there is a value to insert
        if (root == null) {
            root = new Node<>(key, value);
            return false;
        }//Empty tree
        Node<K, V> parent = null;
        Node<K, V> current = root;
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp == 0) {
                current.value = value;
                return true;
            }//Value already exists so ONLY part that should return true
            parent = current;
            if (cmp < 0) {
                current = current.left;
            }
            else {
                current = current.right;
            }
        }//Traverse bst
        Node<K, V> newNode = new Node<>(key, value);
        if (key.compareTo(parent.key) < 0) {
            parent.left = newNode;
        }//Inserts as left child
        else {
            parent.right = newNode;
        }//Inserts as right child
        return false;
    }//End insert function

    @Override
    public V find(K key) {
        Node<K, V> current = root;
        while (current != null){
            int compare = key.compareTo(current.key);
            if (compare < 0) {
                current = current.left;
            }//Key is less than parent val
            else if (compare > 0){
                current = current.right;
            }//Key is greater than parent val
            else {
                return current.value;
            }//Key is the same and return the node
        }//Traverse bst
        return null;
    }//End find function

    @Override
    public boolean delete(K key) {
        Node<K, V> parent = null;
        Node<K, V> current = root;
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp == 0) {
                if (current.left == null && current.right == null) {
                    if (parent == null) {
                        root = null; // Deleting the root node
                    }//THIS IS THE ROOT NODE WITH NO CHILDREN
                    else if (current == parent.left) {
                        parent.left = null;
                    }//Deleting node
                    else {
                        parent.right = null;
                    }//Deleting Node
                }// Case 1: Node to delete has no children
                else if (current.left == null) {
                    if (parent == null) {
                        root = current.right;
                    }//Set the root to right child
                    else if (current == parent.left) {
                        parent.left = current.right;
                    }// Deleting a left child with a right child
                    else {
                        parent.right = current.right;
                    }// Deleting a right child with a right child
                }// Case 2A: Node to delete has ONLY RIGHT child
                else if (current.right == null) {
                    if (parent == null) {
                        root = current.left;
                    }//Set the root to left child
                    else if (current == parent.left) {
                        parent.left = current.left; // Deleting a left child with a left child
                    }// Replace a left child with a left child
                    else {
                        parent.right = current.left; // Deleting a right child with a left child
                    }// Replace a right child with a left child
                }// Case 2B: Node to delete has ONLY LEFT child
                else {
                    Node<K, V> successor = getSuccessorNode(current); //Helper function to get child nodes
                    if (parent == null) {
                        root = successor;
                    }//Sets child as a root node
                    else if (current == parent.left) {
                        parent.left = successor;
                    }// Deleting a left child with two children
                    else {
                        parent.right = successor;
                    }// Deleting a right child with two children
                    successor.left = current.left;
                }// Case 3: Node to delete has two children
                return true; // Node deleted successfully
            }//Correct pair found
            else if (cmp < 0) {
                parent = current;
                current = current.left;
            }// Search in the left subtree
            else {
                parent = current;
                current = current.right;
            }// Search in the right subtree
        }//Check node value
        return false; // Key not found, node not deleted
    }
    private Node<K, V> getSuccessorNode(Node<K, V> node) {
        Node<K, V> successorParent = node;
        Node<K, V> successor = node;
        Node<K, V> current = node.right; // Go to the right child
        while (current != null) {
            successorParent = successor;
            successor = current;
            current = current.left;
        }// Keep going left to find the minimum value

        if (successor != node.right) {
            successorParent.left = successor.right;
            successor.right = node.right;
        }//Replace  successor right child with node left child
        return successor;
    }//End helper function
    @Override
    public int getSize() {
        return SizeCounter(root); //Calls helper function
    }
    private int SizeCounter(Node<K, V> node){
        if (node == null) {
            return 0;
        }//Checks base and empty nodes (BASE CASE)
        else {
            return 1 + SizeCounter(node.left) + SizeCounter(node.right);
        }//Recursively grab the child nodes size
    }//Help function

    @Override
    public Iterator<K> iterator() {
        ListQueue<Node<K, V>> queue = new ListQueue<>();
        if (root != null) {
            queue.enqueue(root);
        }//checks there is a bst to iterate

        return new Iterator<K>() {
            @Override
            public boolean hasNext() {
                return queue.getSize() > 0;
            }//Checks for if there are more nodes to iterte thru

            @Override
            public K next() {
                if (!hasNext()) {
                    return null; 
                }//No nodes
                else {
                    Node<K, V> current = queue.dequeue();
                    if (current.left != null) {
                        queue.enqueue(current.left);
                    }//Get left node
                    if (current.right != null) {
                        queue.enqueue(current.right);
                    }//Get right node
                    return current.key;
                }//Yes Nodes
            }//Actually gets the next nodes
        };//ANON CLASS THAT DEFINES HASNEXT AND NEXT
    }

    public class ListQueue<E> implements Queue<E>{
        private class Node{
            E value;
            Node next;
            Node(E newValue){
                super();
                value = newValue;
            }
        }

        //public static E test;
        private Node front;
        private Node back;

        private int size;

        public ListQueue(){
            super();
            front = null;
            back = null;
            size=0;
        }


        public int getSize(){
            return size;
        }
        @Override
        public void enqueue(E toAdd) {
            if (front==null){
                front = new Node(toAdd);
                back = front;
                size = 1;
                return;
            } else {
                back.next = new Node(toAdd);
                back = back.next;
                size++;
            }
        }

        @Override
        public E dequeue() {
            if (front==null){ return null;}
            E toRet = front.value;
            front = front.next;
            size--;
            return toRet;
        }

        @Override
        public E front() {
            if (front == null) { return null;}
            return front.value;
        }

    }

}
