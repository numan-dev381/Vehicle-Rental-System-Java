import java.util.ArrayList;
import java.util.Scanner;

// Parent class
class Vehicle {
    protected String brand;
    protected String model;
    protected double rentPerDay;
    protected boolean available;

    public Vehicle(String brand, String model, double rentPerDay) {
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    public void displayInfo(int id) {
        System.out.println(id + ". " + brand + " " + model
                + " | Daily Rent: " + rentPerDay
                + " | Available: " + available);
    }
}

// Child class: Car
class Car extends Vehicle {
    public Car(String brand, String model, double rentPerDay) {
        super(brand, model, rentPerDay);
    }
}

// Child class: Bike
class Bike extends Vehicle {
    public Bike(String brand, String model, double rentPerDay) {
        super(brand, model, rentPerDay);
    }
}

// Main class
public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("Toyota", "Corolla", 5000));
        vehicles.add(new Car("Honda", "Civic", 6000));
        vehicles.add(new Bike("Honda", "CD 70", 1000));

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");

        for (int i = 0; i < vehicles.size(); i++) {
            vehicles.get(i).displayInfo(i + 1);
        }

        System.out.print("\nSelect vehicle number: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > vehicles.size()
                || !vehicles.get(choice - 1).available) {
            System.out.println("Invalid selection or vehicle unavailable.");
        } else {
            System.out.print("Enter rental days: ");
            int days = input.nextInt();

            if (days <= 0) {
                System.out.println("Invalid number of days.");
            } else {
                Vehicle selected = vehicles.get(choice - 1);

                double total = selected.calculateRent(days);
                selected.available = false;

                System.out.println("\n===== RENTAL DETAILS =====");
                System.out.println("Vehicle: " + selected.brand
                        + " " + selected.model);
                System.out.println("Rental Days: " + days);
                System.out.println("Total Rent: Rs. " + total);
                System.out.println("Vehicle rented successfully!");
            }
        }

        input.close();
    }
}
