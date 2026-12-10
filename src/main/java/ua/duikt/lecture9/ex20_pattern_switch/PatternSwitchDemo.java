package ua.duikt.lecture9.ex20_pattern_switch;

public class PatternSwitchDemo {
    public static void main(String[] args) {
        Object obj = "Java";
        switch (obj) {
            case Integer i -> System.out.println("Це ціле число: " + i);
            case String s -> System.out.println("Це рядок: " + s);
            case null -> System.out.println("Немає значення");
            default -> System.out.println("Інший тип");
        }

        // Додатково: перевірка всіх гілок
        Object[] values = {42, null, 3.14};
        for (Object value : values) {
            switch (value) {
                case Integer i -> System.out.println("Це ціле число: " + i);
                case String s -> System.out.println("Це рядок: " + s);
                case null -> System.out.println("Немає значення");
                default -> System.out.println("Інший тип");
            }
        }
    }
}
