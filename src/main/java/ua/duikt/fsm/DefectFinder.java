package ua.duikt.fsm;

import java.util.ArrayList;
import java.util.List;

/**
 * Повний перебір рядків над алфавітом {T, E, S, x} для пошуку рядків,
 * які містять "TEST", але автомат за діаграмою не переводить у стан F.
 * Символ 'x' позначає будь-який інший символ.
 */
public class DefectFinder {

    private static final char[] ALPHABET = {'T', 'E', 'S', 'x'};

    public static void main(String[] args) {
        TestWordAutomaton diagram = new DiagramAutomaton();
        TestWordAutomaton fixed = new FixedAutomaton();

        for (int length = 4; length <= 8; length++) {
            List<String> defects = new ArrayList<>();
            int withTest = 0;
            for (String s : allStrings(length)) {
                if (!s.contains("TEST")) continue;
                withTest++;
                if (diagram.run(s) != State.F) defects.add(s);
            }
            System.out.printf("Довжина %d: рядків з TEST – %d, з них не розпізнано за схемою – %d%n",
                    length, withTest, defects.size());
            if (!defects.isEmpty() && defects.size() <= 12) {
                System.out.println("   " + defects);
            }
        }

        // перевірка виправленого автомата на тому ж переборі
        int errors = 0;
        for (int length = 0; length <= 8; length++) {
            for (String s : allStrings(length)) {
                if (s.contains("TEST") != (fixed.run(s) == State.F)) errors++;
            }
        }
        System.out.println("Помилок виправленого автомата на всіх рядках довжиною 0..8: " + errors);
    }

    private static List<String> allStrings(int length) {
        List<String> result = new ArrayList<>();
        int total = (int) Math.pow(ALPHABET.length, length);
        for (int n = 0; n < total; n++) {
            StringBuilder sb = new StringBuilder();
            int k = n;
            for (int i = 0; i < length; i++) {
                sb.append(ALPHABET[k % ALPHABET.length]);
                k /= ALPHABET.length;
            }
            result.add(sb.toString());
        }
        return result;
    }
}
