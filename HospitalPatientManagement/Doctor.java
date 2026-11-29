package HospitalPatientManagement;

public class Doctor extends Person {
    private final double consultationFee;

    public Doctor(String name, double consultationFee) {
        super(name);
        if (!Double.isFinite(consultationFee) || consultationFee < 0) {
            throw new IllegalArgumentException(
                    "Consultation fee must be a non-negative number.");
        }
        this.consultationFee = consultationFee;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Doctor: %s | Consultation fee: %.2f%n",
                getName(), consultationFee);
    }
}
