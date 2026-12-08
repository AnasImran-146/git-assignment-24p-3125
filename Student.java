public class Student{
    private String name;
    private String rollNumber;
    private double[] marks;

    public Student(String name, String rollNumber, double[] marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName(){
        return name;
    }

    public String getRollNumber(){
        return rollNumber;
    }

    public double average(){
        if (marks.length == 0) {
            return 0;
        }
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }
}