package util;

public interface CollectionOfItemsADT<T> {

    /** Adds an item to the end of the list. Returns true if successful, false if the list is full */
    public boolean add(T item);

    /** Gets the object at the specified index. Returns null if index is invalid */
    public T get(int index);

    /** Returns the number of items currently in the collection */
    public int size();

    /** Returns a string containing all the items in the collection */
    public String toString();
}
