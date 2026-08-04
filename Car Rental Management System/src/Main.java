import java.util.Scanner;

public class Main {
    private static final int MAX_CARS = 20;
    private static final int MAX_CUSTOMERS = 20;

    private static Car[] fleet = new Car[MAX_CARS];
    private static Customer[] customers = new Customer[MAX_CUSTOMERS];

    private static int carCount = 0;
    private static int customerCount = 0;
    private static double totalIncome = 0.0;

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   WELCOME TO SPEEDWAY RENTALS SYSTEM   ");
        System.out.println("========================================");

        int choice = -1;
        while (choice != 0) {
            displayMenu();
            System.out.print("Enter your choice: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
                handleChoice(choice);
            } else {
                System.out.println("Error: Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Regular Car");
        System.out.println("2. Add Luxury Car");
        System.out.println("3. Add Customer");
        System.out.println("4. Display All Cars");
        System.out.println("5. Display Available Cars");
        System.out.println("6. Rent a Car");
        System.out.println("7. Return a Car");
        System.out.println("8. Search Car by ID");
        System.out.println("9. Search Car by Brand");
        System.out.println("10. Display All Customers");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1: addCar(false); break;
            case 2: addCar(true); break;
            case 3: addCustomer(); break;
            case 4: displayAllCars(); break;
            case 5: displayAvailableCars(); break;
            case 6: rentCar(); break;
            case 7: returnCar(); break;
            case 8: searchCarById(); break;
            case 9: searchCarByBrand(); break;
            case 10: displayAllCustomers(); break;
            case 0: exitProgram(); break;
            default: System.out.println("Error: Invalid choice. Please select from the menu.");
        }
    }


    private static void addCar(boolean isLuxury) {
        if (carCount >= MAX_CARS) {
            System.out.println("Error: Fleet limit reached (Max " + MAX_CARS + " cars).");
            return;
        }

        System.out.print("Enter Car ID: ");
        int id = scanner.nextInt();
        if (findCarById(id) != null) {
            System.out.println("Error: Car ID already exists.");
            return;
        }

        scanner.nextLine(); // consume newline
        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Year (1990-2026): ");
        int year = scanner.nextInt();
        if (year < 1990 || year > 2026) {
            System.out.println("Error: Year must be between 1990 and 2026.");
            return;
        }

        System.out.print("Enter Price per Day: ");
        double price = scanner.nextDouble();
        if (price <= 0) {
            System.out.println("Error: Price per day must be greater than zero.");
            return;
        }

        if (isLuxury) {
            System.out.print("Enter Insurance Fee: ");
            double insurance = scanner.nextDouble();
            if (insurance < 0) {
                System.out.println("Error: Insurance fee cannot be negative.");
                return;
            }
            fleet[carCount++] = new LuxuryCar(id, brand, model, year, price, insurance);
            System.out.println("Success: Luxury Car added successfully with ID: " + id);
        } else {
            fleet[carCount++] = new Car(id, brand, model, year, price);
            System.out.println("Success: Regular Car added successfully with ID: " + id);
        }
    }


    private static void addCustomer() {
        if (customerCount >= MAX_CUSTOMERS) {
            System.out.println("Error: Customer limit reached (Max " + MAX_CUSTOMERS + " customers).");
            return;
        }

        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        if (findCustomerById(id) != null) {
            System.out.println("Error: Customer ID already exists.");
            return;
        }

        scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        customers[customerCount++] = new Customer(id, name, phone);
        System.out.println("Success: Customer " + name + " added successfully with ID: " + id);
    }


    private static void displayAllCars() {
        if (carCount == 0) {
            System.out.println("No cars in the fleet.");
            return;
        }
        System.out.println("\n--- All Fleet Cars ---");
        for (int i = 0; i < carCount; i++) {
            System.out.println((i + 1) + ". " + fleet[i]);
        }
    }


    private static void displayAvailableCars() {
        int availableCount = 0;
        System.out.println("\n--- Available Cars ---");
        for (int i = 0; i < carCount; i++) {
            if (fleet[i].isAvailable()) {
                System.out.println(fleet[i]);
                availableCount++;
            }
        }
        if (availableCount == 0) {
            System.out.println("No cars are currently available.");
        } else {
            System.out.println("Total Available Cars: " + availableCount);
        }
    }


    private static void rentCar() {
        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();
        Customer customer = findCustomerById(customerId);

        if (customer == null) {
            System.out.println("Error: Customer not found.");
            return;
        }

        if (customer.getRentedCarId() != -1) {
            System.out.println("Error: Customer already holds a rented car.");
            return;
        }

        System.out.print("Enter Car ID to rent: ");
        int carId = scanner.nextInt();
        Car car = findCarById(carId);

        if (car == null) {
            System.out.println("Error: Car not found.");
            return;
        }

        if (!car.isAvailable()) {
            System.out.println("Error: Car is already rented.");
            return;
        }

        System.out.print("Enter Number of Rental Days: ");
        int days = scanner.nextInt();

        if (days <= 0) {
            System.out.println("Error: Number of days must be greater than zero.");
            return;
        }

        if (car instanceof LuxuryCar) {
            if (days < LuxuryCar.MIN_RENTAL_DAYS) {
                System.out.println("Error: Luxury cars must be rented for at least " + LuxuryCar.MIN_RENTAL_DAYS + " days.");
                return;
            }
        }


        double cost = car.calculateRentalCost(days);
        car.setAvailable(false);
        customer.setRentedCarId(car.getId());
        customer.setRentedDays(days);
        customer.addPayment(cost);
        totalIncome += cost;

        // طباعة الإيصال
        System.out.println("\n========================================");
        System.out.println("             RENTAL RECEIPT             ");
        System.out.println("========================================");
        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Car: " + car.getBrand() + " " + car.getModel());
        System.out.println("Days: " + days);
        System.out.printf("Total Cost (incl. 14%% tax): $%.2f\n", cost);
        System.out.println("========================================");
    }


    private static void returnCar() {
        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();
        Customer customer = findCustomerById(customerId);

        if (customer == null) {
            System.out.println("Error: Customer not found.");
            return;
        }

        if (customer.getRentedCarId() == -1) {
            System.out.println("Error: This customer currently has no rented car.");
            return;
        }

        Car car = findCarById(customer.getRentedCarId());
        if (car != null) {
            car.setAvailable(true);
        }

        System.out.println("Success: Car " + car.getBrand() + " " + car.getModel() + " has been returned.");
        customer.setRentedCarId(-1);
        customer.setRentedDays(0);
    }


    private static void searchCarById() {
        System.out.print("Enter Car ID: ");
        int id = scanner.nextInt();
        Car car = findCarById(id);
        if (car != null) {
            System.out.println("Car Found: " + car);
        } else {
            System.out.println("Error: Car with ID " + id + " not found.");
        }
    }


    private static void searchCarByBrand() {
        scanner.nextLine();
        System.out.print("Enter Brand Name: ");
        String brand = scanner.nextLine();

        int matches = 0;
        System.out.println("\n--- Search Results ---");
        for (int i = 0; i < carCount; i++) {
            if (fleet[i].getBrand().equalsIgnoreCase(brand)) {
                System.out.println(fleet[i]);
                matches++;
            }
        }

        if (matches == 0) {
            System.out.println("No cars found for brand: " + brand);
        } else {
            System.out.println("Total cars found: " + matches);
        }
    }


    private static void displayAllCustomers() {
        if (customerCount == 0) {
            System.out.println("No customers registered yet.");
            return;
        }
        System.out.println("\n--- Registered Customers ---");
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i]);
        }
    }


    private static void exitProgram() {
        System.out.println("\n========================================");
        System.out.println("         SUMMARY ON EXIT                ");
        System.out.println("========================================");
        System.out.println("Total Cars registered: " + carCount);
        System.out.println("Total Customers registered: " + customerCount);
        System.out.printf("Total Office Income: $%.2f\n", totalIncome);
        System.out.println("========================================");
        System.out.println("Thank you for using SpeedWay Rentals System. Goodbye!");
    }


    private static Car findCarById(int id) {
        for (int i = 0; i < carCount; i++) {
            if (fleet[i].getId() == id) return fleet[i];
        }
        return null;
    }

    private static Customer findCustomerById(int id) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getId() == id) return customers[i];
        }
        return null;
    }
}