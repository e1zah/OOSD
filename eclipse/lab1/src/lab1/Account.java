package lab1;

public class Account 
{
    private String name;
    private String address;
    private double balance;

    public Account(String name, String address, double balance) 
    {
        this.name = name;
        this.address = address;
        this.balance = balance;
    }

   
    public String getName() 
    {
    	 return name; 
    	 }
    public void setName(String name) 
    { 
     	this.name = name;
    	}

    public String getAddress() 
    {
    	  return address;
    	  }
    
    public void setAddress(String address) 
    { 
    	  this.address = address; 
    	  }

    public double getBalance() 
    {
    	  return balance; 
    	}
    
    public void setBalance(double balance)
    {
    	   this.balance = balance; 
    	   }

    
    public void deposit(double amount) 
    {
        if(amount > 0)
        {
            this.balance += amount;
        } else {
            System.out.println("Deposit must be positive!");
        }
    }

    
    public void withdraw(double amount)
    {
        if(amount > 0 && amount <= balance) 
        {
            this.balance -= amount;
        } else {
            System.out.println("Insufficient funds or invalid withdrawal!");
        }
    }

   
    public String toString() 
    {
        return "Account name: " + name + "\nAddress: " + address + "\nBalance: €" + balance;
    }
}
