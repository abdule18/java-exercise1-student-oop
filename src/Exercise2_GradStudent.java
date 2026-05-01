public class Exercise2_GradStudent extends Exercise1_Student {

    private String researchLab;

    public Exercise2_GradStudent(String name, double gpa, String researchLab) {
        super(name, gpa); // calls parent constructor
        this.researchLab = researchLab;
    }

    @Override
    public String getStatus() {
        String baseStatus = super.getStatus();
        return baseStatus + " They research in the " + researchLab + " lab.";
    }
}