package ua.duikt.lecture9.ex16_instanceof;

record Student(String name, int id, double averageGrade) {}

public class InstanceofDemo {
    public static void main(String[] args) {
        Object obj = new Student("Іван", 12345, 90.5);
        if (obj instanceof Student s) {
            System.out.println("Студент: " + s.name());
        }

        // instanceof у логічних виразах
        Object[] values = {5, 42, "текст"};
        for (Object value : values) {
            obj = value;
            if (obj instanceof Integer i && (i > 0 && i < 10)) {
                System.out.println("Це ціле число між 1 і 10: " + i);
            } else {
                System.out.println(obj + " – умова не виконується");
            }
        }
    }
}
