import java.util.Scanner;

public class CounsellingSystemManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataStore datastore = new DataStore();
        datastore.loadSampleData();

        System.out.println("=== Student Counselling Appointment System ===");

        while (true) {
            System.out.println("\n1. View Students");
            System.out.println("2. View Counsellors");
            System.out.println("3. Book Appointment");
            System.out.println("4. View All Appointments");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n-- Student List --");
                    for (Student s : datastore.getAllStudents()) System.out.println(s);
                    break;

                case 2:
                    System.out.println("\n-- Counsellor List --");
                    for (Counsellor c : datastore.getAllCounsellors()) System.out.println(c);
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String sid = sc.nextLine();
                    Student s = datastore.findStudentById(sid);
                    if (s == null) {
                        System.out.println("Invalid Student ID!");
                        break;
                    }

                    System.out.print("Enter Counsellor ID: ");
                    String cid = sc.nextLine();
                    Counsellor c = datastore.findCounsellorById(cid);
                    if (c == null || !c.isAvailable()) {
                        System.out.println("Invalid or Unavailable Counsellor!");
                        break;
                    }

                    System.out.print("Enter Date (dd/mm/yyyy): ");
                    String date = sc.nextLine();
                    if (!Validator.isValidDate(date)) {
                        System.out.println("Invalid date format!");
                        break;
                    }

                    System.out.print("Enter Time (hh:mm AM/PM): ");
                    String time = sc.nextLine();
                    if (!Validator.isValidTime(time)) {
                        System.out.println("Invalid time format!");
                        break;
                    }

                    Appointment appt = new Appointment(s, c, date, time);
                    datastore.addAppointment(appt);
                    System.out.println("\n✅ Appointment booked successfully!\n" + appt);
                    break;

                case 4:
                    System.out.println("\n-- All Appointments --");
                    for (Appointment a : datastore.getAllAppointments()) System.out.println(a + "\n");
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
