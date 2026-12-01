/*Develop a Java program to create a class Reservation in Railway 
Reservation Management System with methods to reserve seats. The 
application should:Handle invalid seat numbers.Handle incorrect 
user input.Throw a custom exception Seat Already Booked Exception.Use 
multiple catch clauses.Use finally to display transaction completion status.*/
import java.util.*;

class SeatAlreadyBookedException extends Exception
{
    SeatAlreadyBookedException(String msg)
    {
        super(msg);
    }
}

class Reservation
{
    boolean seats[] = new boolean[6];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException
    {
        if(seatNo < 1 || seatNo > 5)
            throw new IllegalArgumentException("Invalid Seat Number!");

        if(seats[seatNo])
            throw new SeatAlreadyBookedException("Seat Already Booked!");

        seats[seatNo] = true;
        System.out.println("Seat Reserved Successfully!");
    }

    void displaySeats()
    {
        System.out.println("\nSeat Status:");

        for(int i = 1; i <= 5; i++)
        {
            if(seats[i])
                System.out.println("Seat " + i + " : Booked");
            else
                System.out.println("Seat " + i + " : Available");
        }
    }
}

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        int choice = 0;

        while(choice != 3)
        {
            System.out.println("\n--- Railway Reservation ---");
            System.out.println("1. Reserve Seat");
            System.out.println("2. Display Seat Status");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            try
            {
                choice = sc.nextInt();

                switch(choice)
                {
                    case 1:
                        System.out.print("Enter Seat Number (1-5): ");
                        int seat = sc.nextInt();

                        r.reserveSeat(seat);
                        break;

                    case 2:
                        r.displaySeats();
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

            catch(InputMismatchException e)
            {
                System.out.println("Incorrect Input! Enter numbers only.");
                sc.nextLine();
            }

            catch(IllegalArgumentException e)
            {
                System.out.println(e.getMessage());
            }

            catch(SeatAlreadyBookedException e)
            {
                System.out.println(e.getMessage());
            }

            finally
            {
                System.out.println("Transaction Completed.");
            }
        }

        sc.close();
    }
}
