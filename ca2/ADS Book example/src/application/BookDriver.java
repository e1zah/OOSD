package application;

import util.CollectionOfItems;

public class BookDriver {

	public static void main(String[] args) {
		
		/* The Thing class has not been created yet, so Thing will give
		 * an error until its completed.
		 */
		CollectionOfItems<Book> myBooks;

		myBooks = new CollectionOfItems<Book>();
		
		Book book1 = new Book("happy", 10);
		Book book2 = new Book("sad",5);
		Book book3= new Book("lol",10);
		
		myBooks.add(book1);
		
		myBooks.add(book2);
		
		myBooks.add(book3);
		
		System.out.println("Number of books are:" + myBooks.size());
		
		//Display the title and page count of the second Book in the list (index 1)
		Book secondBook = myBooks.get(1);
		System.out.println("Second book is" + secondBook.getTitle() + "and number of pages are: " + 
		secondBook.getPages() + "pages" );
		
		System.out.println("Is book2 a long book? " + book2.isLongBook());
		
		//Display the details of all Book objects in the list (by calling toString() on myBooks)
		System.out.println(book1);
		System.out.println(book2);
		System.out.println(book3);
		
		//Display a message indicating whether any of the three Book objects has a title called "Java Basics"
		if (book1.getTitle().equalsIgnoreCase("java basics") ||
			    book2.getTitle().equalsIgnoreCase("java basics") ||
			    book3.getTitle().equalsIgnoreCase("java basics")) {
			    System.out.println("Has Java Basics");
			} else {
			    System.out.println("Does not have Java Basics");
			}

		//Add rest of code here
		
	} 

}
