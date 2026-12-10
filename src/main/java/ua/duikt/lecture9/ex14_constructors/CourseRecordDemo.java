package ua.duikt.lecture9.ex14_constructors;

record CourseRecord(String courseName, int courseId, double creditHours) {
    public CourseRecord {
        if (courseName.isEmpty()) {
            throw new IllegalArgumentException("Назва курсу не може бути порожньою.");
        }
    }
    public CourseRecord(String courseName, int courseId, String creditHours) {
        this(courseName, courseId, Double.parseDouble(creditHours));
    }
}

public class CourseRecordDemo {
    public static void main(String[] args) {
        CourseRecord java = new CourseRecord("Java", 101, 5.0);
        CourseRecord db = new CourseRecord("Бази даних", 102, "4.5");
        System.out.println(java);
        System.out.println(db);
        try {
            new CourseRecord("", 103, "3");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
