package VehicleRentalManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VehicleDAO vehicleDAO = new VehicleDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            vehicleDAO.insertVehicle(readVehicle(scanner));
                            break;
                        case 2:
                            vehicleDAO.displayAvailableVehicles();
                            break;
                        case 3:
                            vehicleDAO.searchVehicle(
                                    readInt(scanner, "Vehicle ID: "));
                            break;
                        case 4:
                            vehicleDAO.rentVehicle(
                                    readInt(scanner, "Vehicle ID: "));
                            break;
                        case 5:
                            vehicleDAO.returnVehicle(
                                    readInt(scanner, "Vehicle ID: "));
                            break;
                        case 6:
                            int days = readInt(scanner, "Rental days: ");
                            vehicleDAO.displayRentalCharges(days);
                            break;
                        case 7:
                            vehicleDAO.deleteVehicle(
                                    readInt(scanner, "Vehicle ID: "));
                            break;
                        case 0:
                            running = false;
                            break;
                        default:
                            System.out.println("Choose a listed option.");
                    }
                } catch (SQLException | IllegalArgumentException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nVehicle Rental Management");
        System.out.println("1. Insert vehicle");
        System.out.println("2. Display available vehicles");
        System.out.println("3. Search vehicle by ID");
        System.out.println("4. Rent vehicle");
        System.out.println("5. Return vehicle");
        System.out.println("6. Calculate rental charges");
        System.out.println("7. Delete vehicle");
        System.out.println("0. Exit");
    }

    private static Vehicle readVehicle(Scanner scanner) {
        int id = readInt(scanner, "Vehicle ID: ");
        System.out.print("Vehicle name: ");
        String name = scanner.nextLine();
        System.out.print("Vehicle type (car/bike/truck): ");
        String type = scanner.nextLine().trim();
        double rentPerDay = readDouble(scanner, "Rent per day: ");
        System.out.print("Availability (available/rented): ");
        String availability = scanner.nextLine();

        if ("car".equalsIgnoreCase(type)) {
            return new Car(id, name, rentPerDay, availability);
        }
        if ("bike".equalsIgnoreCase(type)) {
            return new Bike(id, name, rentPerDay, availability);
        }
        if ("truck".equalsIgnoreCase(type)) {
            return new Truck(id, name, rentPerDay, availability);
        }
        throw new IllegalArgumentException(
                "Vehicle type must be car, bike, or truck.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
