package HospitalPatientManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientDAO {
    public void registerPatient(Patient patient) throws SQLException {
        String sql = "INSERT INTO patients "
                   + "(patientId, patientName, age, disease, doctorName, "
                   + "consultationFee) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setPatientValues(statement, patient);
            statement.executeUpdate();
            System.out.println("Patient registered successfully.");
        }
    }

    public void displayAllPatients() throws SQLException {
        String sql = "SELECT patientId, patientName, age, disease, doctorName, "
                   + "consultationFee FROM patients ORDER BY patientId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            displayResults(results, "No patients found.");
        }
    }

    public void searchPatient(int patientId) throws SQLException {
        String sql = "SELECT patientId, patientName, age, disease, doctorName, "
                   + "consultationFee FROM patients WHERE patientId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, patientId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    createPatient(results).displayDetails();
                } else {
                    System.out.println("Patient not found.");
                }
            }
        }
    }

    public void updateDoctorAssignment(int patientId, Doctor doctor)
            throws SQLException {
        String sql = "UPDATE patients SET doctorName = ?, consultationFee = ? "
                   + "WHERE patientId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, doctor.getName());
            statement.setDouble(2, doctor.getConsultationFee());
            statement.setInt(3, patientId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Doctor assignment updated successfully."
                    : "Patient not found.");
        }
    }

    public void deletePatient(int patientId) throws SQLException {
        String sql = "DELETE FROM patients WHERE patientId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, patientId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Patient deleted successfully." : "Patient not found.");
        }
    }

    private void setPatientValues(PreparedStatement statement, Patient patient)
            throws SQLException {
        statement.setInt(1, patient.getPatientId());
        statement.setString(2, patient.getName());
        statement.setInt(3, patient.getAge());
        statement.setString(4, patient.getDisease());
        statement.setString(5, patient.getDoctor().getName());
        statement.setDouble(6, patient.getDoctor().getConsultationFee());
    }

    private void displayResults(ResultSet results, String emptyMessage)
            throws SQLException {
        boolean found = false;
        while (results.next()) {
            found = true;
            createPatient(results).displayDetails();
        }
        if (!found) {
            System.out.println(emptyMessage);
        }
    }

    private Patient createPatient(ResultSet results) throws SQLException {
        Doctor doctor = new Doctor(results.getString("doctorName"),
                results.getDouble("consultationFee"));
        return new Patient(results.getInt("patientId"),
                results.getString("patientName"), results.getInt("age"),
                results.getString("disease"), doctor);
    }
}
