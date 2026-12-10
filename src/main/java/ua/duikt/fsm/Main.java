package ua.duikt.fsm;

/** Демонстрація роботи автоматів на прикладах із завдання. */
public class Main {
    public static void main(String[] args) {
        TestWordAutomaton diagram = new DiagramAutomaton();
        TestWordAutomaton fixed = new FixedAutomaton();
        String[] inputs = {"abcTESTabc", "abcTES", "TEST", "", "TEXT", "TTEST", "TETEST", "TESTEST"};

        System.out.printf("%-14s | %-9s | %-10s%n", "Рядок", "За схемою", "Виправлений");
        System.out.println("-".repeat(40));
        for (String input : inputs) {
            System.out.printf("%-14s | %-9s | %-10s%n",
                    "\"" + input + "\"", diagram.run(input), fixed.run(input));
        }
    }
}
