
public class Truck extends Car {
protected int weight;
	public Truck(int speed, double price, String colour, int weight)
	{
		super(speed, price, colour);
		this.weight = weight;
	}
	
	public int getWeight()
	{
		return weight;
	}
	
	public void setWeight(int weight)
	{
		this.weight = weight;
	}
	
	public double getSalePrice()
	{
		if(weight > 2000)
		{
			return regularPrice * 0.10;
			
		}else 
			return this.regularPrice *0.20;
	}

	public String toString()
	{
		return super.toString() + "\nWeight: " + this.weight;
}
