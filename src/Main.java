import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        HospitalService service = new HospitalService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Hospital / Clinic Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Search Doctor");
            System.out.println("7. Book Appointment");
            System.out.println("8. View Appointments");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    int pid = service.generatePatientId();
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Disease/Problem: ");
                    String disease = sc.nextLine();
                    service.addPatient(new Patient(pid, pname, age, gender, phone, disease));
                    break;

                case 2:
                    service.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int spid = sc.nextInt();
                    service.searchPatient(spid);
                    break;

                case 4:
                    int did = service.generateDoctorId();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();
                    service.addDoctor(new Doctor(did, dname, spec));
                    break;

                case 5:
                    service.viewDoctors();
                    break;

                case 6:
                    System.out.print("Enter Doctor ID: ");
                    int sdid = sc.nextInt();
                    service.searchDoctor(sdid);
                    break;

                case 7:
                    System.out.print("Enter Patient ID: ");
                    int apPid = sc.nextInt();
                    System.out.print("Enter Doctor ID: ");
                    int apDid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Date (e.g. 2025-12-09): ");
                    String date = sc.nextLine();
                    System.out.print("Enter Time (e.g. 10:30 AM): ");
                    String time = sc.nextLine();
                    service.bookAppointment(apPid, apDid, date, time);
                    break;

                case 8:
                    service.viewAppointments();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
