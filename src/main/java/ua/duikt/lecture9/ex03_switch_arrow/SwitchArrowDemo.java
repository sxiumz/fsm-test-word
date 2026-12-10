package ua.duikt.lecture9.ex03_switch_arrow;

public class SwitchArrowDemo {
    public static void main(String[] args) {
        int credits = 30;
        String status;

        switch (credits) {
            case 30 -> status = "Відмінник";
            case 20 -> status = "Добре";
            case 10 -> status = "Задовільно";
            default -> status = "Потребує додаткового навчання";
        }

        System.out.println("Статус студента: " + status);
    }
}
