package ua.duikt.fsm;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Виправлений автомат")
class FixedAutomatonTest {

    private final TestWordAutomaton automaton = new FixedAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @MethodSource("ua.duikt.fsm.AutomatonTestCases#functionalCases")
    @DisplayName("Функціональні кейси (поведінка не змінилась)")
    void functionalCases(String input, State expected) {
        assertEquals(expected, automaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @MethodSource("ua.duikt.fsm.AutomatonTestCases#fixedCases")
    @DisplayName("Виправлені кейси (повторне 'T')")
    void fixedCases(String input, State expected) {
        assertEquals(expected, automaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> F")
    @ValueSource(strings = {"TEST", "aTEST", "TTEST", "TETEST", "TESTEST", "TTTEST", "xTxTExTESTx"})
    @DisplayName("Будь-який рядок, що містить TEST, дає F")
    void anyStringContainingTestGivesF(String input) {
        assertEquals(State.F, automaton.run(input));
    }

    @Test
    @DisplayName("Результат збігається з String.contains для всіх рядків з алфавіту {T,E,S,x} довжиною до 8")
    void matchesContainsOnAllShortStrings() {
        char[] alphabet = {'T', 'E', 'S', 'x'};
        int checked = 0;
        for (int length = 0; length <= 8; length++) {
            int total = (int) Math.pow(alphabet.length, length);
            for (int n = 0; n < total; n++) {
                StringBuilder sb = new StringBuilder();
                int k = n;
                for (int i = 0; i < length; i++) {
                    sb.append(alphabet[k % alphabet.length]);
                    k /= alphabet.length;
                }
                String s = sb.toString();
                assertEquals(s.contains("TEST"), automaton.run(s) == State.F, "Рядок: " + s);
                checked++;
            }
        }
        assertTrue(checked > 80_000);
    }

    @Test
    @DisplayName("null на вході -> IllegalArgumentException")
    void nullInput() {
        assertThrows(IllegalArgumentException.class, () -> automaton.run(null));
    }
}
