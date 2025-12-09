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
                int id = Integer.parseInt(d[0]);
                String name = d[1];
                int age = Integer.parseInt(d[2]);
                String gender = d[3];
                String phone = d[4];
                String disease = d[5];
                list.add(new Patient(id, name, age, gender, phone, disease));
            }
        } catch (FileNotFoundException e) {
            // first time, ignore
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
                int id = Integer.parseInt(d[0]);
                String name = d[1];
                String spec = d[2];
                list.add(new Doctor(id, name, spec));
            }
        } catch (FileNotFoundException e) {
            // ignore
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
                int id = Integer.parseInt(d[0]);
                int patientId = Integer.parseInt(d[1]);
                int doctorId = Integer.parseInt(d[2]);
                String date = d[3];
                String time = d[4];
                list.add(new Appointment(id, patientId, doctorId, date, time));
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
        if (patients.isEmpty())
            return 1001;
        return patients.get(patients.size() - 1).getId() + 1;
    }

    public int generateDoctorId() {
        if (doctors.isEmpty())
            return 201;
        return doctors.get(doctors.size() - 1).getId() + 1;
    }

    public int generateAppointmentId() {
        if (appointments.isEmpty())
            return 5001;
        return appointments.get(appointments.size() - 1).getId() + 1;
    }

    public void addPatient(Patient p) {
        patients.add(p);
        savePatients();
        System.out.println("Patient added successfully!");
    }

    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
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

    public void addDoctor(Doctor d) {
        doctors.add(d);
        saveDoctors();
        System.out.println("Doctor added successfully!");
    }

    public void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        doctors.forEach(System.out::println);
    }

    public void searchDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                System.out.println(d);
                return;
            }
        }
        System.out.println("Doctor not found.");
    }

    public void bookAppointment(int patientId, int doctorId, String date, String time) {
        boolean patientExists = false;
        for (Patient p : patients) {
            if (p.getId() == patientId) {
                patientExists = true;
                break;
            }
        }
        if (!patientExists) {
            System.out.println("Patient not found, cannot book appointment.");
            return;
        }
        boolean doctorExists = false;
        for (Doctor d : doctors) {
            if (d.getId() == doctorId) {
                doctorExists = true;
                break;
            }
        }
        if (!doctorExists) {
            System.out.println("Doctor not found, cannot book appointment.");
            return;
        }
        for (Appointment a : appointments) {
            if (a.getDoctorId() == doctorId &&
                    a.getDate().equalsIgnoreCase(date) &&
                    a.getTime().equalsIgnoreCase(time)) {
                System.out.println("This slot is already booked for this doctor!");
                return;
            }
        }

        int appId = generateAppointmentId();
        Appointment ap = new Appointment(appId, patientId, doctorId, date, time);
        appointments.add(ap);
        saveAppointments();
        System.out.println("Appointment booked! Appointment ID: " + appId);
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }
}
