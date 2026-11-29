package VehicleRentalManagement;

public class Truck extends Vehicle {
    public Truck(int vehicleId, String vehicleName, double rentPerDay,
                 String availability) {
        super(vehicleId, vehicleName, rentPerDay, availability);
    }

    @Override
    public String getVehicleType() {
        return "Truck";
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
