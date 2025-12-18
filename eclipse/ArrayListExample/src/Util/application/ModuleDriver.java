package application;

import java.util.Scanner;
//import java.util.ArrayList;
import util.ArrayList;  /* I want to use MY version of an ArrayList */

/**
 * Driver class that uses the Module class with an ArrayList
 */
public class ModuleDriver
{
    ArrayList<Module> list; //Global variable

    /**
     * Constructor for objects of class StudentDriver
     */
    public ModuleDriver()
    {
        list = new ArrayList<Module>();
        inputModules();
        displayModules();
    }

    public void inputModules()
    {
        Module s; //local variables
        String name, code;
        int credits;
        
        Scanner scan = new Scanner(System.in);
        for (int count=1; count <=2; count++)
        {
            System.out.print("\nEnter name for module " + count + " : ");
            name = scan.nextLine();
            System.out.print("Enter code for module " + count + " : ");
            code = scan.nextLine();
            System.out.print("Enter number of credits for module " + count + " : ");
            credits = scan.nextInt();
            scan.nextLine();

            //Create a student
            s = new Module(name, code, credits);

            //Add to ArrayList
            list.add(s);
        }
    }

    public void displayModules()
    {
        System.out.println("\nDisplaying all modules....");
       
        
      /* I can't use the FOR-EACH loop on my ArrayList as it only works for collections
       * in the java.lang or java.util packages or basic arrays but I wrote
       * a toString() in my version of the ArrayList to display the entire ArrayList 
       * so I can use that */
        
       /* for (Module m: list)
       
          System.out.println(m.toString()); 
       */
        System.out.println(list.toString());       
    }

    
    public static void main(String[] args)
    {
        new ModuleDriver();
    }
}
