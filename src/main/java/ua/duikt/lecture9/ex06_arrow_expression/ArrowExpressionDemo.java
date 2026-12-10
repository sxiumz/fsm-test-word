package ua.duikt.lecture9.ex06_arrow_expression;

public class ArrowExpressionDemo {
    public static void main(String[] args) {
        String activityType = "лабораторна";
        String assessmentType = switch (activityType) {
            case "лекція", "семінар" -> "тестування";
            case "практика", "лабораторна" -> "лабораторна робота";
            case "курсовий проект" -> "іспит";
            default -> "інше";
        };

        System.out.println("Тип оцінювання: " + assessmentType);
    }
}
