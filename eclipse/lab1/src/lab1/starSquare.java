package lab1;
import java.util.Scanner;
public class starSquare {

	public static void main(String[] args) {
	
	
	Scanner sc = new Scanner(System.in);
	int[] number = new int[0];
	

	System.out.println("Enter an integer");
	int n = sc.nextInt();
	
	for(int k=0; k<n; k++)
	{
		if((k==0) || (k==n-1)) {
	   for(int j=0; j<n;j++)
	
		   System.out.print("* ");
	    System.out.println("");
	}
	else
	{
		  System.out.print("* ");
		  for(int m=0; m<2;m++) {
			  System.out.print("  "); 
		  }
			  
		  System.out.println("* ");
	}
	}

}
}

