package util;

import java.util.LinkedList;

public class CollectionOfItems<T> implements CollectionOfItemsADT<T> {
    private int count;
    private LinkedList<T> itemsList;
    private final int MAX = 5;

    // Constructor
    public CollectionOfItems() {
        this.count = 0;
        this.itemsList = new LinkedList<>();
    }

    // Add an item to the collection (max 5)
    public boolean add(T item) {
        if (size() < MAX) {
            itemsList.add(item);
            count++;
            return true;
        } else {
            return false;
        }
    }

    // Get an item by index
    public T get(int index) {
        if (index < 0 || index >= size()) {
            return null;
        } else {
            return itemsList.get(index);
        }
    }

    // Get number of items
    public int size() {
        return count;
    }

    // Get string of all items
    public String toString() {
        if (size() == 0) return "Collection is empty.";
        String allItems = "";
        for (int i = 0; i < size(); i++) {
            allItems += itemsList.get(i) + "\n";
        }
        return allItems;
    }
}
