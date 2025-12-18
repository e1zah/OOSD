package invoice;
import java.util.ArrayList;
import java.util.Scanner;



public class InvoiceDriver {
	
	static ArrayList<Invoice> invoices = new ArrayList<Invoice>();
	
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub

		Invoice invoice;
		Scanner scan = new Scanner(System.in);
		
		for (int i =0; i<3; i++)
		{
			System.out.println("Input part number: ");
			String number = scan.nextLine();
			
			System.out.println("Input part description: ");
			String description = scan.nextLine();
			
			System.out.println("Input quantity: ");
			int quantity = scan.nextInt();
			
			System.out.println("Input price: ");
			double price = scan.nextDouble();
			
			scan.nextLine();
			invoice = new Invoice(number, description, quantity, price);
			invoices.add(invoice);
			
		}
		double total =0;
		for (Invoice inv : invoices)
		{
			total = total + inv.getInvoiceAmount();
			System.out.println("Details of invoice are: "+ inv.toString());
		}
		
		System.out.println("Total amount of all invoices is " +  total);
		
	}

}
