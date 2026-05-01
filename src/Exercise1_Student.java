public class Exercise1_Student {

    private String name;
    private double gpa;
    protected boolean isActive;

    public Exercise1_Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
        this.isActive = true;
    }

    public String getStatus() {
        String status = isActive ? "Active" : "Inactive";
        return name + " is currently " + status + " with a " + gpa + " GPA.";
    }
}