package Application;

import java.util.Scanner;
import util.ArrayList;

public class BookShelfArrayList {
    ArrayList<Book> list;
    final int SIZE = 3; 


    public BookShelfArrayList() {
        list = new ArrayList<>();

        
        for (int index = 0; index < SIZE; index++) {
            addABook();
        }

        System.out.println("The books are:");
        displayBooks();

        
        removeBook();
        System.out.println("After removal, the books are:");
        displayBooks();
    }

    public void addABook() {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter title: ");
        String title = scan.nextLine();

        System.out.print("Enter author: ");
        String author = scan.nextLine();

        System.out.print("Enter year of publication: ");
        int year = scan.nextInt();
        

        Book aBook = new Book(title, author, "0");
        list.add(aBook);
        System.out.println("Book added successfully");
    }

    public void displayBooks() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println();
    }

    public void removeBook() {
        if (list.size() > 0) {
            Book removed = list.remove();
            System.out.println("Removed book: " + removed.getTitle());
        } else {
            System.out.println("No books to remove");
        }
    }
    
    public void findBook()
    {
    	Book aBook;
    	String author, title;
    	boolean found = false;
    	
    	Scanner scan = new Scanner(System.in);
    	System.out.println("Enter title of book:");
    	String title1 = scan.nextLine();
    	
    	System.out.println("enter author");
    	String author1 = scan.nextLine();
    	
    	Book abook = new Book(title1, author1, "0");
    	
    		for( int i = 0; i< list.size(); i++);
    		if(abook.equals(list.get(SIZE)))
    		{	found = true;
    		
    		System.out.println("we have this book");
    	
    else
    	System.out.println("book does not exist");
    
    	
    	
    }

    public static void main(String[] args) {
        new BookShelfArrayList();
    }
}

