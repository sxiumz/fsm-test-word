package ua.duikt.lecture9.ex13_noncanonical;

record StudentRecord(String name, int studentID, double gpa) {
    public StudentRecord(String name, int studentID, String gpa) {
        this(name, studentID, Double.parseDouble(gpa));
    }
}

public class StudentRecordDemo {
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord("Ірина", 20231, "4.75");
        System.out.println(student);
        System.out.println("GPA як число: " + (student.gpa() + 0.25));
    }
}
