/*Prg 3 - . a) Develop a Java program to create an abstract class 
Energy Source with members Source ID, Source Name, and Energy Generated 
(in kWh). Include an abstract method calculate Efficiency(). Derive the 
classes Solar Energy and Wind Energy from Energy Source and implement 
the method based on the following criteria: For Solar Energy, efficiency
 is calculated as (Energy Generated / 5000) × 100. For Wind Energy, 
 efficiency is calculated as (Energy Generated / 8000) × 100. 
 Display source details and efficiency percentage. Demonstrate 
 dynamic method dispatch using an Energy Source reference.*/
 
 import java.util.*;
abstract class EnergySource
{   int sourceID;
    String sourceName;
    double energyGenerated;
    // Constructor
    EnergySource(int id, String name, double energy)
    {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }
    // Abstract method
    abstract double calculateEfficiency();
    // Display details
    void display()
    {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}
class SolarEnergy extends EnergySource
{
    SolarEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }
    // Calculate solar efficiency
    double calculateEfficiency()
    {
        return (energyGenerated / 5000) * 100;
    }
}
class WindEnergy extends EnergySource
{
    WindEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }
    // Calculate wind efficiency
    double calculateEfficiency()
    {
        return (energyGenerated / 8000) * 100;
    }
}
class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        // Accept Solar Energy details
        System.out.println("Enter Solar Energy Details:");
        System.out.print("Source ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Source Name: ");
        String name1 = sc.nextLine();
        System.out.print("Energy Generated: ");
        double e1 = sc.nextDouble();
        // Accept Wind Energy details
        System.out.println("\nEnter Wind Energy Details:");
        System.out.print("Source ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();
        System.out.print("Source Name: ");
        String name2 = sc.nextLine();
        System.out.print("Energy Generated: ");
        double e2 = sc.nextDouble();
        // Dynamic Method Dispatch
        EnergySource es;
        es = new SolarEnergy(id1, name1, e1);
        System.out.println("\n--- Solar Energy Details ---");
        es.display();
        es = new WindEnergy(id2, name2, e2);
        System.out.println("\n--- Wind Energy Details ---");
        es.display();
        sc.close();
    }
}
