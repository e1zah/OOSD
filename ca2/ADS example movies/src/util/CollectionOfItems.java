package util;

import java.util.LinkedList;

public class CollectionOfItems<T> implements CollectionOfItemsADT<T> {
    private LinkedList<T> itemsList;
    private int count;
    private final int MAX = 5;

    // Constructor
    public CollectionOfItems() {
        this.itemsList = new LinkedList<>();
        this.count = 0;
    }

    // Add an item to the collection (max 5 items)
    public boolean add(T item) {
        if (count < MAX) {
            itemsList.add(item);
            count++;
            return true;
        } else {
            return false;
        }
    }

    // Get an item by index
    public T get(int index) {
        if (index < 0 || index >= count) {
            return null;
        } else {
            return itemsList.get(index);
        }
    }

    // Get number of items
    public int size() {
        return count;
    }

    // Return string representation of all items
    public String toString() {
        if (count == 0) return "Collection is empty.";
        String allItems = "";
        for (int i = 0; i < count; i++) {
            allItems += itemsList.get(i) + "\n";  // calls each object's toString()
        }
        return allItems;
    }
}

