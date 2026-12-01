/*Develop a Java program to create a class Book with members Book ID, 
Title, Author, and Price. Use a constructor to initialize the details. 
Include methods to display book information, overload search() to 
search by Book ID and Title, and create a method that accepts another 
Book object and returns the costlier book. Use a static member to 
maintain the total number of books created. In the main class, create 
multiple book objects and demonstrate all the operations.*/

import java.util.*;

class Book
{
    int bookID;
    String title, author;
    double price;

    static int count = 0;

    // Constructor
    Book(int id, String t, String a, double p)
    {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    // Display book details
    void display()
    {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // Search by Book ID
    void search(int id)
    {
        if(bookID == id)
            display();
    }

    // Search by Title
    void search(String t)
    {
        if(title.equalsIgnoreCase(t))
            display();
    }

    // Return the costlier book
    Book costlier(Book b)
    {
        if(price > b.price)
            return this;
        else
            return b;
    }
}

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book b[] = new Book[n];

        // Accept book details
        for(int i = 0; i < n; i++)
        {
            System.out.println("\nEnter Book " + (i+1) + " details:");

            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            String t = sc.nextLine();

            System.out.print("Author: ");
            String a = sc.nextLine();

            System.out.print("Price: ");
            double p = sc.nextDouble();

            b[i] = new Book(id, t, a, p);
        }

        // Display all books
        System.out.println("\n--- Book Details ---");

        for(int i = 0; i < n; i++)
        {
            b[i].display();
            System.out.println();
        }

        // Search by Book ID
        System.out.print("Enter Book ID to search: ");
        int id = sc.nextInt();

        for(int i = 0; i < n; i++)
            b[i].search(id);

        // Search by Title
        sc.nextLine();
        System.out.print("Enter Title to search: ");
        String t = sc.nextLine();

        for(int i = 0; i < n; i++)
            b[i].search(t);

        // Find costlier book
        if(n >= 2)
        {
            Book expensive = b[0].costlier(b[1]);

            System.out.println("\n--- Costlier Book ---");
            expensive.display();
        }

        // Display total number of books
        System.out.println("\nTotal Books Created: " + Book.count);

        sc.close();
    }
}
