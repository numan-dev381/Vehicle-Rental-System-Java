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
                + " | Daily Rent: Rs. " + rentPerDay
                + " | Available: " + available);
    }
}

// Child classes
class Car extends Vehicle {
    public Car(String brand, String model, double rent) {
        super(brand, model, rent);
    }
}

class Bike extends Vehicle {
    public Bike(String brand, String model, double rent) {
        super(brand, model, rent);
    }
}

class Truck extends Vehicle {
    public Truck(String brand, String model, double rent) {
        super(brand, model, rent);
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
        vehicles.add(new Truck("Hino", "300 Series", 12000));

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");

        for (int i = 0; i < vehicles.size(); i++) {
            vehicles.get(i).displayInfo(i + 1);
        }

        System.out.print("\nSelect vehicle number: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice < 1 || choice > vehicles.size()
                || !vehicles.get(choice - 1).available) {
            System.out.println("Invalid selection or vehicle unavailable.");
        } else {
            System.out.print("Enter customer name: ");
            String name = input.nextLine();

            System.out.print("Enter phone number: ");
            String phone = input.nextLine();

            System.out.print("Enter rental days: ");
            int days = input.nextInt();

            if (days <= 0) {
                System.out.println("Invalid rental days.");
            } else {
                Vehicle selected = vehicles.get(choice - 1);

                Customer customer = new Customer(name, phone);
                Rental rental = new Rental(customer, selected, days);

                selected.available = false;

                rental.displayRentalDetails();

                System.out.println("\nVehicle rented successfully!");
            }
        }

        input.close();
    }
}
