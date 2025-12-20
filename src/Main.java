import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        HospitalService service = new HospitalService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View Appointments");
            System.out.println("8. Cancel Appointment");
            System.out.println("9. Filter Patients by Disease");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    int pid = service.generatePatientId();
                    System.out.print("Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Disease: ");
                    String disease = sc.nextLine();
                    service.addPatient(new Patient(pid, pname, age, gender, phone, disease));
                    break;

                case 2:
                    service.viewPatients();
                    break;

                case 3:
                    System.out.print("Patient ID: ");
                    service.searchPatient(sc.nextInt());
                    break;

                case 4:
                    int did = service.generateDoctorId();
                    System.out.print("Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Specialization: ");
                    String spec = sc.nextLine();
                    System.out.print("Available Days (e.g. Mon-Fri): ");
                    String days = sc.nextLine();
                    System.out.print("Available Time (e.g. 10AM-4PM): ");
                    String time = sc.nextLine();
                    service.addDoctor(new Doctor(did, dname, spec, days, time));
                    break;

                case 5:
                    service.viewDoctors();
                    break;

                case 6:
                    System.out.print("Patient ID: ");
                    int p = sc.nextInt();
                    System.out.print("Doctor ID: ");
                    int d = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();
                    System.out.print("Time: ");
                    String t = sc.nextLine();
                    service.bookAppointment(p, d, date, t);
                    break;

                case 7:
                    service.viewAppointments();
                    break;

                case 8:
                    System.out.print("Appointment ID: ");
                    service.cancelAppointment(sc.nextInt());
                    break;

                case 9:
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    service.filterPatientsByDisease(sc.nextLine());
                    break;

                case 10:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
