/* Prg 3(b) Develop a Java program to create an interface 
Parking Charge containing the methods calculate Charge() and 
display Parking Details(). Create a class Vehicle Parking with 
members Vehicle Number, Vehicle Type, and Parking Hours. Derive
the classes Two Wheeler and Four Wheeler from Vehicle Parking and 
implement the interface. Calculate the parking charge as follows: 
For Two Wheeler, charge Rs. 20 per hour for the first two hours 
and Rs. 10 per hour for each additional hour. For Four Wheeler, 
charge Rs. 50 per hour for the first two hours and Rs. 30 per 
hour for each additional hour. Display vehicle details and total 
parking charge. Demonstrate runtime polymorphism using a Parking 
Charge reference.*/

import java.util.*;

interface ParkingCharge
{
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking
{
    String vehicleNumber, vehicleType;
    int parkingHours;

    // Constructor
    VehicleParking(String no, String type, int hours)
    {
        vehicleNumber = no;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge
{
    TwoWheeler(String no, String type, int hours)
    {
        super(no, type, hours);
    }

    // Calculate parking charge
    public double calculateCharge()
    {
        if(parkingHours <= 2)
            return parkingHours * 20;
        else
            return (2 * 20) + (parkingHours - 2) * 10;
    }

    // Display details
    public void displayParkingDetails()
    {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs." + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge
{
    FourWheeler(String no, String type, int hours)
    {
        super(no, type, hours);
    }

    // Calculate parking charge
    public double calculateCharge()
    {
        if(parkingHours <= 2)
            return parkingHours * 50;
        else
            return (2 * 50) + (parkingHours - 2) * 30;
    }

    // Display details
    public void displayParkingDetails()
    {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs." + calculateCharge());
    }
}

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        ParkingCharge pc;

        // Two Wheeler details
        System.out.println("Enter Two Wheeler Details:");

        System.out.print("Vehicle Number: ");
        String no1 = sc.nextLine();

        System.out.print("Parking Hours: ");
        int h1 = sc.nextInt();
        sc.nextLine();

        pc = new TwoWheeler(no1, "Two Wheeler", h1);

        System.out.println("\n--- Two Wheeler Details ---");
        pc.displayParkingDetails();

        // Four Wheeler details
        System.out.println("\nEnter Four Wheeler Details:");

        System.out.print("Vehicle Number: ");
        String no2 = sc.nextLine();

        System.out.print("Parking Hours: ");
        int h2 = sc.nextInt();

        pc = new FourWheeler(no2, "Four Wheeler", h2);

        System.out.println("\n--- Four Wheeler Details ---");
        pc.displayParkingDetails();

        sc.close();
    }
}
