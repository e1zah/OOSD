import java.util.ArrayList;

public class Client {
    protected String name;
    protected String number;
    

    private ArrayList<Account> accounts;

    public Client(String name, String number) {
        this.name = name;
        this.number = number;
        accounts = new ArrayList<Account>();
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    // ✅ Add these setters
    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getAccountsString() {
        String result = "";
        for (Account a : this.accounts)
            result += a.toString() + "\n";

        return result;
    }

    public double getTotalBalance() {
        double total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
}

