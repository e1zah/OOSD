package util;

import java.util.LinkedList;

public class CollectionOfThings<T> implements CollectionOfThingsADT<T>{
    private int count;
    private LinkedList<T> basicList;
    private final int MAX = 5;
    

    // Constructor
    public CollectionOfThings() {
       this.count = 0;
       this.basicList = new LinkedList<T>();
    }

    // Add an item to the collection, maximum number of items is 5
    public boolean add(T item) {
        if (size() < this.MAX ) {
           this.basicList.add(item);
           this.count++;
           return true;
        }
        else 
        	return false;
    }

    // Get an item by index, assuming the first item is in position 0
    public T get(int index) {
        if (index < 0  || index >= size())
        	return null;
        else
        	return this.basicList.get(index);
    }

    // Get the number of items
    public int size() {
        return count;
    }

    // Creates a string with all of the objects in the list
    public String toString() {
    	String allThings = null;
        for (int i = 0; i < size(); i++) 
           allThings += this.basicList.get(i);
        return allThings;
    }

}

