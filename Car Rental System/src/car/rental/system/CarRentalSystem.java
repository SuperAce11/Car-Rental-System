/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package car.rental.system;

import java.util.*;

/**
 * CAR RENTAL SYSTEM
 * 
 * This program simulates a basic car rental management system.
 * It allows the user to view available cars, rent cars, return them,
 * and see rental records or summary information.
 * 
 * Author: Jefferson Gabisan
 */
public class CarRentalSystem {

    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // === SAMPLE DATA ===
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("C001", "Toyota", "Vios", 2500));
        cars.add(new Car("C002", "Honda", "Civic", 3000));
        cars.add(new Car("C003", "Ford", "Ranger", 4000));

        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("CU001", "John Doe"));
        customers.add(new Customer("CU002", "Jane Smith"));

        List<Rental> rentals = new ArrayList<>();

        // === MENU LOOP ===
        do {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. Display Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. View All Rentals");
            System.out.println("5. View Car Summary");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            // Validate numeric input
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                // === DISPLAY AVAILABLE CARS ===
                case 1:
                    System.out.println("\n--- Available Cars ---");
                    boolean anyAvailable = false;
                    for (Car car : cars) {
                        if (car.isAvailable()) {
                            car.displayInfo();
                            anyAvailable = true;
                        }
                    }
                    if (!anyAvailable) {
                        System.out.println("No cars available for rent at the moment.");
                    }
                    break;

                // === RENT A CAR ===
                case 2:
                    System.out.print("Enter Customer ID: ");
                    String customerId = sc.next();
                    Customer foundCustomer = null;
                    for (Customer c : customers) {
                        if (c.getCustomerId().equalsIgnoreCase(customerId)) {
                            foundCustomer = c;
                            break;
                        }
                    }
                    if (foundCustomer == null) {
                        System.out.println("Customer not found!");
                        break;
                    }

                    System.out.print("Enter Car ID to rent: ");
                    String carId = sc.next();
                    Car foundCar = null;
                    for (Car car : cars) {
                        if (car.getCarId().equalsIgnoreCase(carId) && car.isAvailable()) {
                            foundCar = car;
                            break;
                        }
                    }
                    if (foundCar == null) {
                        System.out.println("Car not available or does not exist.");
                        break;
                    }

                    System.out.print("Enter number of rental days: ");
                    int days = sc.nextInt();
                    if (days <= 0) {
                        System.out.println("Invalid number of days.");
                        break;
                    }

                    Rental rental = new Rental(foundCar, foundCustomer, days);
                    rentals.add(rental);
                    System.out.println("\nCar successfully rented!");
                    rental.displayRentalInfo();
                    break;

                // === RETURN A CAR ===
                case 3:
                    System.out.print("Enter Car ID to return: ");
                    String returnId = sc.next();
                    boolean returned = false;
                    for (Car car : cars) {
                        if (car.getCarId().equalsIgnoreCase(returnId) && !car.isAvailable()) {
                            car.returnCar();
                            returned = true;
                            System.out.println("Car returned successfully!");
                            break;
                        }
                    }
                    if (!returned) {
                        System.out.println("Car not found or already available.");
                    }
                    break;

                // === VIEW RENTAL RECORDS ===
                case 4:
                    System.out.println("\n--- Rental Records ---");
                    if (rentals.isEmpty()) {
                        System.out.println("No rental records found.");
                    } else {
                        for (Rental r : rentals) {
                            r.displayRentalInfo();
                            System.out.println();
                        }
                    }
                    break;

                // === VIEW SUMMARY ===
                case 5:
                    long availableCount = cars.stream().filter(Car::isAvailable).count();
                    long rentedCount = cars.size() - availableCount;
                    System.out.println("\n--- Car Summary ---");
                    System.out.println("Total Cars: " + cars.size());
                    System.out.println("Available Cars: " + availableCount);
                    System.out.println("Currently Rented Cars: " + rentedCount);
                    break;

                // === EXIT ===
                case 6:
                    System.out.println("Thank you for using the Car Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

// ==================== SUPPORTING CLASSES ====================

/**
 * Represents a car in the rental system.
 */
class Car {
    private String carId;
    private String brand;
    private String model;
    private double pricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double pricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rentCar() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }

    public void displayInfo() {
        System.out.println("Car ID: " + carId +
                ", Brand: " + brand +
                ", Model: " + model +
                ", Price/Day: PHP " + pricePerDay +
                ", Available: " + (isAvailable ? "Yes" : "No"));
    }
}

/**
 * Represents a customer in the system.
 */
class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a car rental transaction.
 */
class Rental {
    private Car car;
    private Customer customer;
    private int rentalDays;
    private double totalCost;

    public Rental(Car car, Customer customer, int rentalDays) {
        this.car = car;
        this.customer = customer;
        this.rentalDays = rentalDays;
        this.totalCost = car.getPricePerDay() * rentalDays;
        car.rentCar(); // Mark car as rented
    }

    public void displayRentalInfo() {
        System.out.println("Customer: " + customer.getName() +
                " rented " + car.getBrand() + " " + car.getModel());
        System.out.println("Days: " + rentalDays +
                ", Total Cost: PHP " + totalCost);
    }
}
