/*4. Develop a Java program to create a package transaction containing a 
class Account with members Account Number and Balance. Include methods
 for deposit and withdrawal. Create another package reports containing a 
 class to generate transaction reports. Import both packages into a main application.*/
import java.util.*;
import transaction.Account;
import reports.TransactionReport;
class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int no = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        Account a = new Account(no, bal);

        System.out.print("Enter Deposit Amount: ");
        double d = sc.nextDouble();
        a.deposit(d);

        System.out.print("Enter Withdrawal Amount: ");
        double w = sc.nextDouble();
        a.withdraw(w);

        // Generate report
        TransactionReport r = new TransactionReport();
        r.generateReport(a);

        sc.close();
    }
}
