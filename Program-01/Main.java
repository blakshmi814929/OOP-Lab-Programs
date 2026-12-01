/*1] Lab Program1
Develop a Java program to create a class Student with members USN and Name. 
Include methods to accept and display student details. Create multiple student 
objects and display their information.*/
import java.util.*;
class Student
{
    String USN, Name;
    // Accept student details
    void accept(Scanner sc)
    {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }
    // Display student details
    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}
class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        Student s[] = new Student[n];
        // Create multiple student objects
        for(int i = 0; i < n; i++)
        {
            s[i] = new Student();
            System.out.println("\nEnter details of Student " + (i+1));
            s[i].accept(sc);
        }
        // Display all student details
        System.out.println("\nStudent Details:");
        for(int i = 0; i < n; i++)
        {
            System.out.println("\nStudent " + (i+1));
            s[i].display();
        }
        sc.close();
    }
}
