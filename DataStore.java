import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private List<Student> students = new ArrayList<>();
    private List<Counsellor> counsellors = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    public void loadSampleData() {
        students.add(new Student("S101", "Kishor", "CSE", "kishor@gmail.com"));
        students.add(new Student("S102", "Meena", "ECE", "meena@gmail.com"));

        counsellors.add(new Counsellor("C201", "Dr. Priya", "Career Guidance", true));
        counsellors.add(new Counsellor("C202", "Dr. Anand", "Stress Management", true));
    }

    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public Counsellor findCounsellorById(String id) {
        for (Counsellor c : counsellors) {
            if (c.getCounsellorId().equalsIgnoreCase(id)) return c;
        }
        return null;
    }

    public void addAppointment(Appointment appt) {
        appointments.add(appt);
        appt.getCounsellor().setAvailable(false); // mark counsellor as busy
    }

    public List<Student> getAllStudents() { return students; }
    public List<Counsellor> getAllCounsellors() { return counsellors; }
    public List<Appointment> getAllAppointments() { return appointments; }
}

