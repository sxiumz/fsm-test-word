package ua.duikt.lecture9.ex17_sealed;

public class SealedClassDemo {
    public static void main(String[] args) {
        Course[] courses = {new Math(), new Physics()};
        for (Course c : courses) {
            System.out.println(c.getClass().getSimpleName() + " -> " + c.title());
        }
        System.out.println("Course запечатаний: " + Course.class.isSealed());
        System.out.print("Дозволені підкласи:");
        for (Class<?> sub : Course.class.getPermittedSubclasses()) {
            System.out.print(" " + sub.getSimpleName());
        }
        System.out.println();
    }
}
