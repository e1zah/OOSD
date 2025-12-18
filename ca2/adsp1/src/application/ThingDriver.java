package application;

import util.CollectionOfThings;

public class ThingDriver {

	public static void main(String[] args) {
		
		/* The Thing class has not been created yet, so Thing will give
		 * an error until its completed.
		 */
		CollectionOfThings<Thing> myThings;

		myThings = new CollectionOfThings<Thing>();
		
		
		Thing thing1 = new Thing(" sad ", 10);
		Thing thing2 = new Thing(" depressed ", 15);
		Thing thing3 = new Thing(" happy ", 10);
		
		myThings.add(thing1);
		myThings.add(thing2);
		myThings.add(thing3);
		System.out.println("number of objects in a list" + myThings.size());
		
		Thing secondThing = myThings.get(1);
		System.out.println(" name" + secondThing.getName() + " has vowels " + secondThing.countVowels());
		
		System.out.println(thing1);
		System.out.println(thing2);
		System.out.println(thing3);
		
		if(thing1.getName().equalsIgnoreCase("thing1")||
				thing2.getName().equalsIgnoreCase("thing1")
				||thing3.getName().equalsIgnoreCase("thing1"))
			
			System.out.println(" thing found ");
		
		else
		{
			System.out.println("thing not found");
		}
		//Add rest of code here
		
	} 

}
