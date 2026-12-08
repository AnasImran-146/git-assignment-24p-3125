public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "24P-0001", new double[]{85, 90, 78}),
            new Student("Sara", "24P-0002", new double[]{92, 88, 95}),
            new Student("Ahmed", "24P-0003", new double[]{70, 65, 80})
        };

        for (Student s : students) {
            System.out.printf("%s (%s): %.2f%n",
                    s.getName(), s.getRollNumber(), s.average());
        }
    }
}