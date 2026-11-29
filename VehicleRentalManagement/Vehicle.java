package VehicleRentalManagement;

public abstract class Vehicle {
    private int vehicleId;
    private String vehicleName;
    private double rentPerDay;
    private String availability;

    protected Vehicle(int vehicleId, String vehicleName, double rentPerDay,
                      String availability) {
        setVehicleId(vehicleId);
        setVehicleName(vehicleName);
        setRentPerDay(rentPerDay);
        setAvailability(availability);
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        if (vehicleId <= 0) {
            throw new IllegalArgumentException("Vehicle ID must be positive.");
        }
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        if (vehicleName == null || vehicleName.trim().isEmpty()
                || vehicleName.length() > 100) {
            throw new IllegalArgumentException(
                    "Vehicle name must contain 1 to 100 characters.");
        }
        this.vehicleName = vehicleName.trim();
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public void setRentPerDay(double rentPerDay) {
        if (!Double.isFinite(rentPerDay) || rentPerDay < 0) {
            throw new IllegalArgumentException(
                    "Rent per day must be a non-negative number.");
        }
        this.rentPerDay = rentPerDay;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        if (availability == null
                || !("Available".equalsIgnoreCase(availability.trim())
                || "Rented".equalsIgnoreCase(availability.trim()))) {
            throw new IllegalArgumentException(
                    "Availability must be Available or Rented.");
        }
        this.availability = availability.trim().equalsIgnoreCase("Available")
                ? "Available" : "Rented";
    }

    public abstract String getVehicleType();

    public abstract double calculateRent(int days);

    public void displayDetails() {
        System.out.printf("%d | %s | %s | %.2f/day | %s%n",
                vehicleId, vehicleName, getVehicleType(), rentPerDay,
                availability);
    }
}
