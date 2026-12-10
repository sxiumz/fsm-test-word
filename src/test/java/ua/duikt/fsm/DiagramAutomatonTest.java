package ua.duikt.fsm;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Автомат за діаграмою")
class DiagramAutomatonTest {

    private final TestWordAutomaton automaton = new DiagramAutomaton();

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @MethodSource("ua.duikt.fsm.AutomatonTestCases#functionalCases")
    @DisplayName("Функціональні кейси")
    void functionalCases(String input, State expected) {
        assertEquals(expected, automaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" містить TEST, але стан не F")
    @MethodSource("ua.duikt.fsm.AutomatonTestCases#stringsWithDefect")
    @DisplayName("Дефект: рядки з TEST, які автомат не розпізнає")
    void defectIsReproduced(String input) {
        assertTrue(input.contains("TEST"));
        assertNotEquals(State.F, automaton.run(input));
    }

    @Test
    @DisplayName("null на вході -> IllegalArgumentException")
    void nullInput() {
        assertThrows(IllegalArgumentException.class, () -> automaton.run(null));
    }
}
