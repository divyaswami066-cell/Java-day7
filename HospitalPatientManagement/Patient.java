package HospitalPatientManagement;

public class Patient extends Person {
    private final int patientId;
    private final int age;
    private final String disease;
    private final Doctor doctor;

    public Patient(int patientId, String patientName, int age, String disease,
                   Doctor doctor) {
        super(patientName);
        if (patientId <= 0) {
            throw new IllegalArgumentException("Patient ID must be positive.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        if (disease == null || disease.trim().isEmpty()
                || disease.length() > 100) {
            throw new IllegalArgumentException(
                    "Disease must contain 1 to 100 characters.");
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor is required.");
        }
        this.patientId = patientId;
        this.age = age;
        this.disease = disease.trim();
        this.doctor = doctor;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    @Override
    public void displayDetails() {
        System.out.printf(
                "%d | %s | age: %d | %s | Doctor: %s | Fee: %.2f%n",
                patientId, getName(), age, disease, doctor.getName(),
                doctor.getConsultationFee());
    }
}
