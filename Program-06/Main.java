/*8.  Develop a Java program to accept a student's email address and 
perform the following string operations:Determine and display the 
length of the email address.Extract and display the username (the 
part of the email address before the @ symbol).Extract and display 
the domain name (the part of the email address after the @ symbol) 
and compare it with the valid domain "bmsce.ac.in" to verify whether
 the email belongs to the institution.Convert the complete email address
  to lowercase and display the modified string.Check whether the email 
  address starts with a given prefix (such as a student registration number) 
  and display an appropriate message.Check whether the email address ends 
  with the valid domain "bmsce.ac.in" and display the result.Replace the domain 
  "bmsce.ac.in" with "cse.bmsce.ac.in" and display the updated email address.Check 
  whether the email address contains a specific character or sequence (such as "cse" 
  or "2025") and display the result.Remove any leading or trailing spaces in the 
  entered email address and display the trimmed email using an appropriate string 
  method.Compare two email addresses entered by the user and display whether they 
  are identical, ignoring case differences.*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Accept email
        System.out.print("Enter Email Address: ");
        String email = sc.nextLine();

        // 1. Length
        System.out.println("Length: " + email.length());

        // 2. Username
        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        // 3. Domain
        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if(domain.equalsIgnoreCase("bmsce.ac.in"))
            System.out.println("Valid BMSCE Email");
        else
            System.out.println("Not a BMSCE Email");

        // 4. Convert to lowercase
        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        // 5. Check prefix
        System.out.print("Enter Prefix: ");
        String prefix = sc.nextLine();

        if(email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Prefix does not match");

        // 6. Check suffix
        if(email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Invalid domain ending");

        // 7. Replace domain
        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        // 8. Check character or sequence
        System.out.print("Enter sequence to search: ");
        String str = sc.nextLine();

        if(email.contains(str))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        // 9. Remove leading and trailing spaces
        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        // 10. Compare two emails
        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if(email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
    }
}
