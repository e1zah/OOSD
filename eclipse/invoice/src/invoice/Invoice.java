package invoice;


public class Invoice {
	
	private String number;
	private String description;
	private int quantity;
	private double price;

	public Invoice(String n, String d, int q, double price)
	{
		this.number = n;
		this.description = d;
		this.quantity = q;
		this.price = price;
	}
	
	public String getNumber()
	{
		return number;
	}
	
	public void setNumber(String number)
	{
		this.number = number;
	}
	
	public String getDescription()
	{
		return description;
	}
	
	public void setDescription(String d)
	{
		this.description = d;
	}
	
	public int getQuantity()
	{
		return quantity;
	}
	
	public void setQuantity(int q)
	{
		this.quantity = q;
		
	}
	
	public double getPrice()
	{
		return price;
	}
	
	public void setPrice(double price)
	{
		this.price = price;
	}
	
	public double getInvoiceAmount()
	{
		double amount = quantity * price;
		if(quantity < 0)
		{
			quantity = 0;
		}
		if(price < 0.0)
		{
			price = 0.0;
		}
		return quantity * price;
	}
	
	public String toString()
	{
		return "\npart number" + String.valueOf(number)
				+ "\nPart Description: " + this.description
				+ "\nQuantity: " + this.quantity
				+ "\nPrice: " + this.price;
	}
	
}
