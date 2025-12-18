package application;

import util.CollectionOfItems;

public class MovieDriver {

    public static void main(String[] args) {

        // Create a collection for Movie objects
        CollectionOfItems<Movie> myMovies = new CollectionOfItems<Movie>();
        
        Movie movie1 = new Movie("Avengers", 120, 9.9);
        Movie movie2 = new Movie("Fall out", 146, 8.5);
        Movie movie3 = new Movie("Men in Black ", 100, 7.8);
        
        myMovies.add(movie1);
        myMovies.add(movie2);
        myMovies.add(movie3);
        
        System.out.println("total movies are: " + myMovies.size());
        
        Movie secondMovie = myMovies.get(1);
        System.out.println("movie title: " + secondMovie.getTitle() + "duration: " +
        secondMovie.getDuration() + "Rating: " + secondMovie.getRating());
        
        System.out.println(movie1);
        System.out.println(movie2);
        System.out.println(movie3);
        
        int count = 0;
        for (int i = 0; i < myMovies.size(); i++) {
            Movie m = myMovies.get(i);
            if (m.isFeatureLength() && m.isHighRated()) {
                count++;
            }
        }
        System.out.println("\nNumber of movies that are both feature-length and high-rated: " + count);
        
        
        
        if(movie1.getTitle().equalsIgnoreCase("inception") ||
        		movie2.getTitle().equalsIgnoreCase("inception") ||
        				movie3.getTitle().equalsIgnoreCase("inception"))
        				{
        	System.out.println("\n movie does not contain inception");
        				
        				}
        else 
        {
        	System.out.println("movie conatins inception");
        	
        }
        
     // Calculate and display average rating
        double totalRating = 0.0;
        for (int i = 0; i < myMovies.size(); i++) {
            totalRating += myMovies.get(i).getRating();
        }
        double averageRating = totalRating / myMovies.size();
        System.out.println("\nAverage rating of all movies: " + averageRating);

        			
        				}
        
    }