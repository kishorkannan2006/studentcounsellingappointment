public class Appointment {
    private Student student;
    private Counsellor counsellor;
    private String date;
    private String time;

    public Appointment(Student student, Counsellor counsellor, String date, String time) {
        this.student = student;
        this.counsellor = counsellor;
        this.date = date;
        this.time = time;
    }

    public Student getStudent() { return student; }
    public Counsellor getCounsellor() { return counsellor; }
    public String getDate() { return date; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return "Appointment Details:\n" +
               "Student: " + student.getName() + " (" + student.getStudentId() + ")\n" +
               "Counsellor: " + counsellor.getName() + " (" + counsellor.getSpecialization() + ")\n" +
               "Date: " + date + ", Time: " + time;
    }
}
