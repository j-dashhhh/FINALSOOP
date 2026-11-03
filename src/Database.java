
import java.io.*;
import java.util.ArrayList;

public class Database {

    private static final String PATIENT_FILE = "patients.txt";
    private static final String DOCTOR_FILE = "doctors.txt";
    private static final String APPOINTMENT_FILE = "appointments.txt";

    // Save records to text files
    private static void saveRecord(String filename, String[] data) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filename, true))) {

            writer.write(String.join("|", data));
            writer.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Error saving record: " + e.getMessage(), e);
        }
    }

    // Load records from text files
    private static ArrayList<String[]> loadRecords(String filename) {

        ArrayList<String[]> records = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (!data[0].isEmpty()) {
                    records.add(data);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error loading records: " + e.getMessage(), e);
        }

        return records;
    }

    // Save patient
    public static void addPatient(String[] patient) {
        saveRecord(PATIENT_FILE, patient);
    }

    // Save doctor
    public static void addDoctor(String[] doctor) {
        saveRecord(DOCTOR_FILE, doctor);
    }

    // Save appointment
    public static void addAppointment(String[] appointment) {
        saveRecord(APPOINTMENT_FILE, appointment);
    }

    // Get all patients
    public static ArrayList<String[]> getPatients() {
        return loadRecords(PATIENT_FILE);
    }

    // Get all doctors
    public static ArrayList<String[]> getDoctors() {
        return loadRecords(DOCTOR_FILE);
    }

    // Get all appointments
    public static ArrayList<String[]> getAppointments() {
        return loadRecords(APPOINTMENT_FILE);
    }

    // Delete patient
    public static void deletePatient(String id) {

        ArrayList<String[]> patients = getPatients();

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(PATIENT_FILE))) {

            for (String[] patient : patients) {

                if (!patient[0].equals(id)) {
                    writer.write(String.join("|", patient));
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error deleting patient: " + e.getMessage(), e);
        }
    }
}
