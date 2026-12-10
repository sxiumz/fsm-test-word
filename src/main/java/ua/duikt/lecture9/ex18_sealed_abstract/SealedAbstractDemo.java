package ua.duikt.lecture9.ex18_sealed_abstract;

public class SealedAbstractDemo {
    public static void main(String[] args) {
        Course[] courses = {new Math(), new Physics()};
        for (Course course : courses) {
            course.courseDetails();
        }
    }
}
