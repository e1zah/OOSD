
public class Sedan extends Car {

	protected int length;
	public Sedan(int speed, double price, String colour, int length)
	{
		super(speed, price, colour);
		this.length = length;
	}
	
	public int getLength()
	{
		return length;
	}
	
	public void setLength(int length)
	{
		this.length = length;
	}
	
	public double getSalePrice()
	{
		if(length > 20)
		{
			return regularPrice *0.05;
		}else 
			return regularPrice *0.0;
		
	}
	public String toString()
	{
		return super.toString() + "\nLength: " + this.length;

}
