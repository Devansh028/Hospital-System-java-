import java.io.*;
import java.util.*;

public class HospitalService {

    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Appointment> appointments;

    private static final String PATIENT_FILE = "patients.txt";
    private static final String DOCTOR_FILE = "doctors.txt";
    private static final String APPOINTMENT_FILE = "appointments.txt";

    public HospitalService() {
        patients = loadPatients();
        doctors = loadDoctors();
        appointments = loadAppointments();
    }

    private List<Patient> loadPatients() {
        List<Patient> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(PATIENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                list.add(new Patient(
                        Integer.parseInt(d[0]),
                        d[1],
                        Integer.parseInt(d[2]),
                        d[3],
                        d[4],
                        d[5]));
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading patients: " + e.getMessage());
        }
        return list;
    }

    private List<Doctor> loadDoctors() {
        List<Doctor> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(DOCTOR_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                list.add(new Doctor(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2],
                        d[3],
                        d[4]));
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading doctors: " + e.getMessage());
        }
        return list;
    }

    private List<Appointment> loadAppointments() {
        List<Appointment> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(APPOINTMENT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                Appointment a = new Appointment(
                        Integer.parseInt(d[0]),
                        Integer.parseInt(d[1]),
                        Integer.parseInt(d[2]),
                        d[3],
                        d[4]);
                a.setStatus(d[5]);
                list.add(a);
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading appointments: " + e.getMessage());
        }
        return list;
    }

    private void savePatients() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATIENT_FILE))) {
            for (Patient p : patients) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving patients: " + e.getMessage());
        }
    }

    private void saveDoctors() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DOCTOR_FILE))) {
            for (Doctor d : doctors) {
                bw.write(d.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving doctors: " + e.getMessage());
        }
    }

    private void saveAppointments() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(APPOINTMENT_FILE))) {
            for (Appointment a : appointments) {
                bw.write(a.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving appointments: " + e.getMessage());
        }
    }

    public int generatePatientId() {
        return patients.isEmpty() ? 1001 : patients.get(patients.size() - 1).getId() + 1;
    }

    public int generateDoctorId() {
        return doctors.isEmpty() ? 201 : doctors.get(doctors.size() - 1).getId() + 1;
    }

    public int generateAppointmentId() {
        return appointments.isEmpty() ? 5001 : appointments.get(appointments.size() - 1).getId() + 1;
    }

    public void addPatient(Patient p) {
        patients.add(p);
        savePatients();
        System.out.println("Patient added successfully!");
    }

    public void viewPatients() {
        patients.forEach(System.out::println);
    }

    public void searchPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                System.out.println(p);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    public void filterPatientsByDisease(String disease) {
        boolean found = false;
        for (Patient p : patients) {
            if (p.getDisease().equalsIgnoreCase(disease)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No patients found with disease: " + disease);
        }
    }

    public void addDoctor(Doctor d) {
        doctors.add(d);
        saveDoctors();
        System.out.println("Doctor added successfully!");
    }

    public void viewDoctors() {
        doctors.forEach(System.out::println);
    }

    public boolean isDoctorAvailable(int doctorId, String day) {
        for (Doctor d : doctors) {
            if (d.getId() == doctorId &&
                    d.getAvailableDays().toLowerCase().contains(day.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public void bookAppointment(int patientId, int doctorId, String date, String time) {

        if (!isDoctorAvailable(doctorId, date)) {
            System.out.println("Doctor not available on this day.");
            return;
        }

        for (Appointment a : appointments) {
            if (a.getDoctorId() == doctorId &&
                    a.getDate().equals(date) &&
                    a.getTime().equals(time) &&
                    a.getStatus().equals("BOOKED")) {
                System.out.println("Slot already booked!");
                return;
            }
        }

        int id = generateAppointmentId();
        appointments.add(new Appointment(id, patientId, doctorId, date, time));
        saveAppointments();
        System.out.println("Appointment booked! ID: " + id);
    }

    public void cancelAppointment(int appointmentId) {
        for (Appointment a : appointments) {
            if (a.getId() == appointmentId) {
                a.setStatus("CANCELLED");
                saveAppointments();
                System.out.println("Appointment cancelled successfully.");
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    public void viewAppointments() {
        appointments.forEach(System.out::println);
    }
}
