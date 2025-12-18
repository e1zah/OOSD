package application;

public class Book {
    protected String title;
    protected int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    // Returns true if the book has more than 300 pages
    public boolean isLongBook() {
        return pages > 300;
    }

    @Override
    public String toString() {
        return "Book titled " + title + " with " + pages + " pages";
    }
}
