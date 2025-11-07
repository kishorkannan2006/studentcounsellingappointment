public class Counsellor {
    private String counsellorId;
    private String name;
    private String specialization;
    private boolean available;

    public Counsellor(String counsellorId, String name, String specialization, boolean available) {
        this.counsellorId = counsellorId;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
    }

    public String getCounsellorId() { return counsellorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Counsellor ID: " + counsellorId + ", Name: " + name +
               ", Specialization: " + specialization + ", Available: " + available;
    }
}
