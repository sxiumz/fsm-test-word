package ua.duikt.lecture9.ex15_getter;

record StudentGrade(String name, double grade) {
    public double getDiscountedGrade(double percentage) {
        return grade - (grade * percentage / 100.0);
    }
}

public class StudentGradeDemo {
    public static void main(String[] args) {
        StudentGrade sg = new StudentGrade("Андрій", 90.0);
        System.out.println("Оцінка після зниження на 10%: " + sg.getDiscountedGrade(10));
        System.out.println("Початкова оцінка не змінилась: " + sg.grade());
    }
}
