
public class Account 
{
	protected String accountNo;
	protected double balance;
	private boolean saving;
	public Account(String accountNo, double balance, boolean saving)
	{
		this.accountNo = accountNo;
		this.balance = balance;
		this.saving = saving;
	}

	public String getAccountNo()
	{
		return this.accountNo;
	}
	
	public double getBalance()
	{
		return this.balance;
	}
	
	public String toString()
	{
		String type;
		if(this.saving==true)
		{
			type = "Savings Account";
		}
			else
			{
				type = "normal account";
		}
		return "Number" + this.accountNo + " | " + type + " | Balance" + String.valueOf(this.balance);
	}
}
