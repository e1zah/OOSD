package util;

public interface CollectionOfItemsADT<T> {

    /** Adds an item to the end of the collection.
     * Returns true if the item was added, false if the collection is full (max 5 items). */
    public boolean add(T item);

    /** Gets the object at the specified index.
     * Returns null if index is invalid. */
    public T get(int index);

    /** Returns the number of items currently in the collection. */
    public int size();

    /** Returns a string containing all items in the collection. */
    public String toString();
}
