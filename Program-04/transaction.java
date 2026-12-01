//transaction package
package transaction;
public class Account
{    int accountNumber;
    double balance;
    // Constructor
    public Account(int no, double bal)
    {        accountNumber = no;
        balance = bal;
    }
    // Deposit amount
    public void deposit(double amount)
    {        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    // Withdraw amount
    public void withdraw(double amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
        else
            System.out.println("Insufficient Balance");
    }
    // Get balance
    public double getBalance()
    {        return balance;
    }

    public int getAccountNumber()
    {  return accountNumber;
    }
}
