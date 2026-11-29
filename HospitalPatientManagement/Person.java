package HospitalPatientManagement;

public abstract class Person {
    private final String name;

    protected Person(String name) {
        if (name == null || name.trim().isEmpty() || name.length() > 100) {
            throw new IllegalArgumentException(
                    "Name must contain 1 to 100 characters.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public abstract void displayDetails();
}
