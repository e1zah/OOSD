import java.util.Scanner;
public class bankAccount {

protected String customerName;
protected double balance;
protected double money;
protected double withdraw;
protected boolean loanApproved = true;

public bankAccount(String name, double balance, double money, double withdraw)
{
	this.customerName = name;
	this.balance = 0;
	this.money = 0;
	this.withdraw = 0;


	}

public String getCustomerName()
{
	return customerName;
}

public void setCustomerName(String name)
{
	this.customerName = name;
}



public void deposit(double money)
{
	this.balance = this.balance + money;
}

public void withdraw(double money)
{
	this.balance = this.balance - money;
}


public boolean loadApproved() {
Scanner scan = new Scanner(System.in);
double loanAmount;
System.out.println("Amount to be borrowed: ");
loanAmount = scan.nextDouble();

if(loanAmount <= (this.balance * 0.8))
{
	return true;
	
}else 
	return false;

}
public String toString()
{
	return "the amount information" + "account number" + this.b
}
}
