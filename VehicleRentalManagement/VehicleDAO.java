package VehicleRentalManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehicleDAO {
    public void insertVehicle(Vehicle vehicle) throws SQLException {
        String sql = "INSERT INTO vehicles "
                   + "(vehicleId, vehicleName, vehicleType, rentPerDay, "
                   + "availability) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicle.getVehicleId());
            statement.setString(2, vehicle.getVehicleName());
            statement.setString(3, vehicle.getVehicleType());
            statement.setDouble(4, vehicle.getRentPerDay());
            statement.setString(5, vehicle.getAvailability());
            statement.executeUpdate();
            System.out.println("Vehicle inserted successfully.");
        }
    }

    public void displayAvailableVehicles() throws SQLException {
        String sql = "SELECT vehicleId, vehicleName, vehicleType, rentPerDay, "
                   + "availability FROM vehicles WHERE availability = ? "
                   + "ORDER BY vehicleType, vehicleName";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "Available");
            try (ResultSet results = statement.executeQuery()) {
                displayVehicles(results, null);
            }
        }
    }

    public void searchVehicle(int vehicleId) throws SQLException {
        String sql = "SELECT vehicleId, vehicleName, vehicleType, rentPerDay, "
                   + "availability FROM vehicles WHERE vehicleId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    createVehicle(results).displayDetails();
                } else {
                    System.out.println("Vehicle not found.");
                }
            }
        }
    }

    public void rentVehicle(int vehicleId) throws SQLException {
        updateAvailability(vehicleId, "Rented", "Available",
                "Vehicle rented successfully.", "Vehicle not found or is not available.");
    }

    public void returnVehicle(int vehicleId) throws SQLException {
        updateAvailability(vehicleId, "Available", "Rented",
                "Vehicle marked available.", "Vehicle not found or is not currently rented.");
    }

    public void deleteVehicle(int vehicleId) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE vehicleId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Vehicle deleted successfully." : "Vehicle not found.");
        }
    }

    public void displayRentalCharges(int days) throws SQLException {
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be positive.");
        }
        String sql = "SELECT vehicleId, vehicleName, vehicleType, rentPerDay, "
                   + "availability FROM vehicles WHERE availability = ? "
                   + "ORDER BY vehicleType, vehicleName";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "Available");
            try (ResultSet results = statement.executeQuery()) {
                displayVehicles(results, days);
            }
        }
    }

    private void updateAvailability(int vehicleId, String newAvailability,
                                    String currentAvailability,
                                    String successMessage, String noUpdateMessage)
            throws SQLException {
        String sql = "UPDATE vehicles SET availability = ? "
                   + "WHERE vehicleId = ? AND availability = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, newAvailability);
            statement.setInt(2, vehicleId);
            statement.setString(3, currentAvailability);
            System.out.println(statement.executeUpdate() > 0
                    ? successMessage : noUpdateMessage);
        }
    }

    private void displayVehicles(ResultSet results, Integer rentalDays)
            throws SQLException {
        boolean found = false;
        while (results.next()) {
            found = true;
            Vehicle vehicle = createVehicle(results);
            if (rentalDays == null) {
                vehicle.displayDetails();
            } else {
                System.out.printf("%s (%s): %d day(s) = %.2f%n",
                        vehicle.getVehicleName(), vehicle.getVehicleType(),
                        rentalDays, vehicle.calculateRent(rentalDays));
            }
        }
        if (!found) {
            System.out.println(rentalDays == null
                    ? "No available vehicles found."
                    : "No available vehicles to calculate rental charges.");
        }
    }

    private Vehicle createVehicle(ResultSet results) throws SQLException {
        int id = results.getInt("vehicleId");
        String name = results.getString("vehicleName");
        double rentPerDay = results.getDouble("rentPerDay");
        String availability = results.getString("availability");

        switch (results.getString("vehicleType")) {
            case "Car":
                return new Car(id, name, rentPerDay, availability);
            case "Bike":
                return new Bike(id, name, rentPerDay, availability);
            case "Truck":
                return new Truck(id, name, rentPerDay, availability);
            default:
                throw new SQLException("Unsupported vehicle type: "
                        + results.getString("vehicleType"));
        }
    }
}
