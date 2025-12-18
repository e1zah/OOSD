package Application;

public class Book {

	protected String title;
	protected String author;
	protected int year;
	
	public Book(String title, String author, String string) 
	{
		this.title = title;
		this.author = author;
		this.year = year;
		
	}
	
	public String getTitle()
	{
		return title;

	
	}
	
	public void setTitle(String title)
	{
		this.title = title;
	}
	
	public String getAuthor()
	{
		return author;
	}
	
	public void setAuthor(String author)
	{
		this.author = author;
	}
	
	public int getYear()
	{
		return year;
	}
	
	public void setYear(int year)
	{
		this.year = 0;
	}
	
	 public boolean equals(Object o)
	 {
		 Book b = (Book)o;
		 
			 if(this.title.equalsIgnoreCase(b.getTitle()) &&
					 this.author.equalsIgnoreCase(b.getAuthor()) &&
					 this.year==(b.getYear()))
			 {
				 System.out.println("both books are the same");
				return true;
			 }
			 else 
				 return false;
				 
		 
	}
	 
	 public String toString()
	 {
		 return "The book"+ this.title +
				 "was written by" + this.author +
				 "in" + this.year;
	 }
	 
	 }


