package util;

public interface CollectionOfThingsADT<T> {
	
	/** This method adds an item to the end of the list. A maximum of 5 items
	 * are allowed in the list and so this method returns true if the item was inserted,
	 * false if the list is full and so the item cannot be inserted.
	 * @param item
	 * @return
	 */
	public boolean add(T item);
	
	/** This method gets an object in the list at position index assuming the 
	 * first item is in position 0. If there is no item at that index, null is returned
	 * @param index
	 * @return T
	 */
	public T get(int index);
	
	
	/** This methods returns the number of items in the list 
	 * @return int
	 */
	 public int size();

	 /** This methods returns a string containing all of the items
	  * in the list.
	  * @return String
	  */
	 
	 
	 String toString();
}
