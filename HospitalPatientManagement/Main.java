package HospitalPatientManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PatientDAO patientDAO = new PatientDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            patientDAO.registerPatient(readPatient(scanner));
                            break;
                        case 2:
                            patientDAO.displayAllPatients();
                            break;
                        case 3:
                            patientDAO.searchPatient(
                                    readInt(scanner, "Patient ID: "));
                            break;
                        case 4:
                            updateDoctorAssignment(scanner, patientDAO);
                            break;
                        case 5:
                            patientDAO.deletePatient(
                                    readInt(scanner, "Patient ID: "));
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
        System.out.println("\nHospital Patient Management");
        System.out.println("1. Register patient");
        System.out.println("2. Display all patients");
        System.out.println("3. Search patient by ID");
        System.out.println("4. Update doctor assignment");
        System.out.println("5. Delete patient");
        System.out.println("0. Exit");
    }

    private static Patient readPatient(Scanner scanner) {
        int id = readInt(scanner, "Patient ID: ");
        System.out.print("Patient name: ");
        String name = scanner.nextLine();
        int age = readInt(scanner, "Age: ");
        System.out.print("Disease: ");
        String disease = scanner.nextLine();
        Doctor doctor = readDoctor(scanner);
        return new Patient(id, name, age, disease, doctor);
    }

    private static void updateDoctorAssignment(Scanner scanner,
                                               PatientDAO patientDAO)
            throws SQLException {
        int patientId = readInt(scanner, "Patient ID: ");
        Doctor doctor = readDoctor(scanner);
        patientDAO.updateDoctorAssignment(patientId, doctor);
    }

    private static Doctor readDoctor(Scanner scanner) {
        System.out.print("Doctor name: ");
        String name = scanner.nextLine();
        double fee = readDouble(scanner, "Consultation fee: ");
        return new Doctor(name, fee);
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
