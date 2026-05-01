public class Main {

    public static void main(String[] args) {

        System.out.println("--- Exercise 1 & 2: Classes and Inheritance ---");

        Exercise1_Student student1 = new Exercise1_Student("John Doe", 2.8);
        Exercise2_GradStudent student2 = new Exercise2_GradStudent("Jane Smith", 4.0, "Cybersecurity");

        System.out.println(student1.getStatus());
        System.out.println(student2.getStatus());

        exercise3Polymorphism();
    }

    public static void exercise3Polymorphism() {

        System.out.println("\n--- Exercise 3: Polymorphism ---");

        Exercise1_Student undergrad = new Exercise1_Student("Alice", 3.5);
        Exercise2_GradStudent grad = new Exercise2_GradStudent("Bob", 3.9, "AI Data");
        Robot bot = new Robot();

        Object[] entities = {undergrad, grad, bot};

        for (Object entity : entities) {
            if (entity instanceof Exercise1_Student) {
                System.out.println(((Exercise1_Student) entity).getStatus());
            } else if (entity instanceof Robot) {
                System.out.println(((Robot) entity).getStatus());
            }
        }
    }
}