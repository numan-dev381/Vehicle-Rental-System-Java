import java.util.ArrayList;
import java.util.Scanner;

class Vehicle {
    protected String brand, model;
    protected double rentPerDay;
    protected boolean available = true;

    public Vehicle(String brand, String model, double rent) {
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rent;
    }

    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    public void displayInfo(int id) {
        System.out.println(id + ". " + brand + " " + model
                + " | Rent: Rs. " + rentPerDay
                + " | Available: " + available);
    }
}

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

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Vehicle> vehicles = new ArrayList<>();
        ArrayList<Rental> rentals = new ArrayList<>();

        vehicles.add(new Car("Toyota", "Corolla", 5000));
        vehicles.add(new Car("Honda", "Civic", 6000));
        vehicles.add(new Bike("Honda", "CD 70", 1000));
        vehicles.add(new Truck("Hino", "300 Series", 12000));

        int choice;

        do {
            System.out.println("\n===== VEHICLE RENTAL SYSTEM =====");
            System.out.println("1. View Vehicles");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Return Vehicle");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                for (int i = 0; i < vehicles.size(); i++) {
                    vehicles.get(i).displayInfo(i + 1);
                }

            } else if (choice == 2) {
                for (int i = 0; i < vehicles.size(); i++) {
                    vehicles.get(i).displayInfo(i + 1);
                }

                System.out.print("Select vehicle number: ");
                int id = input.nextInt();
                input.nextLine();

                if (id < 1 || id > vehicles.size()
                        || !vehicles.get(id - 1).available) {
                    System.out.println("Vehicle unavailable or invalid!");
                    continue;
                }

                System.out.print("Customer name: ");
                String name = input.nextLine();

                System.out.print("Phone number: ");
                String phone = input.nextLine();

                System.out.print("Rental days: ");
                int days = input.nextInt();

                if (days <= 0) {
                    System.out.println("Invalid rental days!");
                    continue;
                }

                Vehicle vehicle = vehicles.get(id - 1);
                Customer customer = new Customer(name, phone);
                Rental rental = new Rental(customer, vehicle, days);

                vehicle.available = false;
                rentals.add(rental);

                rental.displayRentalDetails();
                System.out.println("Vehicle rented successfully!");

            } else if (choice == 3) {
                System.out.print("Enter vehicle number to return: ");
                int id = input.nextInt();

                if (id < 1 || id > vehicles.size()) {
                    System.out.println("Invalid vehicle number!");
                    continue;
                }

                Vehicle vehicle = vehicles.get(id - 1);

                if (vehicle.available) {
                    System.out.println("This vehicle is not rented.");
                } else {
                    vehicle.available = true;
                    System.out.println("Vehicle returned successfully!");
                }

            } else if (choice == 4) {
                System.out.println("Thank you for using our system!");

            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        input.close();
    }
}
