package lab1;
import java.util.ArrayList;
import java.util.Scanner;

public class Transactions {
	

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	ArrayList<Account>  accounts = new ArrayList<Account>(); 
	for(int i = 1; i<=3; i++)
	{
		System.out.println("Enter your account" + i);
		
		System.out.println("\nEnter account holders name ");
		String name = scan.nextLine();
		
		System.out.println("\nEnter address");
		String address = scan.nextLine();
		
		System.out.println("\nEnter balance");
		double balance = scan.nextDouble();
		scan.nextLine();
		
		Account acc = new Account(name, address, balance);

		System.out.print("\nEnter deposit amount: ");
		double deposit = scan.nextDouble();
		acc.deposit(deposit);
		
		System.out.print("Enter withdraw amount: ");
		double withdraw = scan.nextDouble();
		acc.withdraw(withdraw);
		scan.nextLine();
	
    accounts.add(acc);
    System.out.println(acc);

	}
scan.close();
	}
}
