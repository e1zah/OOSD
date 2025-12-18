
public abstract class Car {

	protected int speed;
	protected double regularPrice;
	protected String colour;
	
		
	public Car( int speed, double price, String colour)
	{
		this.speed = speed;
		this.regularPrice = price;
		this.colour = colour;
		}
	
	public int getSpeed()
	{
		return speed;

	

	}
	public void setSpeed(int speed)
	{
		this.speed = speed;
	}

	public double getPrice()
	{
		return regularPrice;
	}
	
	public void setPrice(double price)
	{
		this.regularPrice = price;
	}
	
	public String getColour()
	{
		return colour;
	}
	
	public void setColour(String colour)
	{
		this.colour = colour;
	}
	
	public abstract double getSalePrice();
	
	public String toString()
	{
		return "\nSpeed: " + this.speed 
				+ "\n Regular Price: " + this.regularPrice
				+ "\nColour: " + this.colour;
				
	}
}

