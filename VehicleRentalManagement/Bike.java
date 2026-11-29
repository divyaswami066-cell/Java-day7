package VehicleRentalManagement;

public class Bike extends Vehicle {
    public Bike(int vehicleId, String vehicleName, double rentPerDay,
                String availability) {
        super(vehicleId, vehicleName, rentPerDay, availability);
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    @Override
    public double calculateRent(int days) {
        validateDays(days);
        return getRentPerDay() * days;
    }

    private void validateDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Rental days must be positive.");
        }
    }
}
