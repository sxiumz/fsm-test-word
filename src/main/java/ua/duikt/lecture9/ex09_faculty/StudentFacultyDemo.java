package ua.duikt.lecture9.ex09_faculty;

public class StudentFacultyDemo {

    enum Faculty { Engineering, Law, Medicine, Arts, Other }

    // Додаткове завдання: тип навчання
    enum StudyType { FullTime, PartTime }

    public static void main(String[] args) {
        String[] students = {
            "Іван Іваненко", "Ольга Петрів", "Сергій Ковальчук", "Марія Шевченко",
            "Андрій Олійник", "Галина Гончар", "Тарас Довженко", "Микола Вернигора",
            "Людмила Сокіл", "Ірина Кравець", "Павло Сидоренко", "Катерина Яремчук",
            "Іван Коваленко" // доданий студент – обробляється гілкою default
        };

        for (String student : students) {
            Faculty faculty = switch (student) {
                case "Іван Іваненко", "Ольга Петрів", "Сергій Ковальчук" -> Faculty.Engineering;
                case "Марія Шевченко", "Андрій Олійник", "Галина Гончар" -> Faculty.Law;
                case "Тарас Довженко", "Микола Вернигора" -> Faculty.Medicine;
                case "Людмила Сокіл", "Ірина Кравець", "Павло Сидоренко", "Катерина Яремчук" -> Faculty.Arts;
                default -> Faculty.Other;
            };
            if (faculty == Faculty.Other)
                System.out.println(student + " не належить до відомого факультету");
            else
                System.out.println(student + " належить до факультету " + faculty);
        }

        System.out.println();
        System.out.println("Додаткове завдання: врахування типу навчання");
        for (String student : students) {
            StudyType studyType = switch (student) {
                case "Ольга Петрів", "Галина Гончар", "Микола Вернигора", "Павло Сидоренко" -> StudyType.PartTime;
                default -> StudyType.FullTime;
            };
            Faculty faculty = switch (student) {
                case "Іван Іваненко", "Ольга Петрів", "Сергій Ковальчук" -> Faculty.Engineering;
                case "Марія Шевченко", "Андрій Олійник", "Галина Гончар" -> Faculty.Law;
                // медичний факультет приймає лише студентів денної форми
                case "Тарас Довженко", "Микола Вернигора" ->
                        studyType == StudyType.FullTime ? Faculty.Medicine : Faculty.Other;
                case "Людмила Сокіл", "Ірина Кравець", "Павло Сидоренко", "Катерина Яремчук" -> Faculty.Arts;
                default -> Faculty.Other;
            };
            System.out.printf("%-18s %-9s -> %s%n", student, studyType, faculty);
        }
    }
}
