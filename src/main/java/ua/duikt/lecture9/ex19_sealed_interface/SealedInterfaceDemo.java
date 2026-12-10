package ua.duikt.lecture9.ex19_sealed_interface;

public class SealedInterfaceDemo {
    public static void main(String[] args) {
        CourseIF[] courses = {new Math(), new Physics()};
        for (CourseIF course : courses) {
            // switch за запечатаним інтерфейсом вичерпний без default
            String kind = switch (course) {
                case Math m -> "точні науки";
                case Physics p -> "природничі науки";
            };
            System.out.println(course.courseName() + " (" + kind + ")");
        }
    }
}
