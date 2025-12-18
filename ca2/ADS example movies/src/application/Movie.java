package application;

public class Movie {

	protected String title;
	protected int duration;
	protected double rating;
	
	public Movie(String title, int duration, double rating)
	{
		this.title = title;
		this.duration = duration;
		this.rating = rating;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public int getDuration()
	{
		return duration;
	}
	
	public double getRating()
	{
		return rating;
	}
	
	public boolean isFeatureLength()
	{
	return duration > 120;
	}
	
	public boolean isHighRated()
	{
	return rating >=8.0;
	}
	
	public String toString()
	{
	return "The movie titled" + this.title + this.duration + "mintues" + "rating: " + this.rating;
	}
}
