package ua.duikt.fsm;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.params.provider.Arguments.arguments;

/** Набори тестових даних, спільні для тестів обох автоматів. */
final class AutomatonTestCases {

    private AutomatonTestCases() {
    }

    /** Функціональні кейси: результат однаковий для автомата за схемою і виправленого. */
    static Stream<Arguments> functionalCases() {
        return Stream.of(
                // приклади з умови
                arguments("abcTESTabc", State.F),
                arguments("abcTES", State.Q3),
                // граничні випадки
                arguments("", State.S),
                arguments("abc", State.S),
                // кожен проміжний стан
                arguments("T", State.Q1),
                arguments("TE", State.Q2),
                arguments("TES", State.Q3),
                arguments("TEST", State.F),
                arguments("xyzT", State.Q1),
                arguments("xyzTE", State.Q2),
                // слово на початку, в кінці, кілька разів, F поглинає решту
                arguments("TESTabc", State.F),
                arguments("abcTEST", State.F),
                arguments("TESTTEST", State.F),
                arguments("TESTEST", State.F),
                arguments("TEST123TES", State.F),
                // обрив на кожному кроці (переходи !E, !S, !T в S)
                arguments("TX", State.S),
                arguments("TEX", State.S),
                arguments("TESX", State.S),
                arguments("TEXT", State.Q1),
                // регістр, пробіли, схожі символи
                arguments("test", State.S),
                arguments("TeST", State.Q1),
                arguments("TE ST", State.Q1),
                arguments("ТEST", State.Q1) // перша літера – кирилична «Т»
        );
    }

    /** Рядки, що містять "TEST", на яких автомат за схемою НЕ доходить до F. */
    static Stream<String> stringsWithDefect() {
        return Stream.of("TTEST", "TETEST", "TETTTEST", "TTTTEST", "abTTESTcd", "TETESTabc");
    }

    /** Очікувані стани виправленого автомата для дефектних і пов'язаних із ними рядків. */
    static Stream<Arguments> fixedCases() {
        return Stream.of(
                arguments("TTEST", State.F),
                arguments("TETEST", State.F),
                arguments("TETTTEST", State.F),
                arguments("TTTTEST", State.F),
                arguments("abTTESTcd", State.F),
                arguments("TETESTabc", State.F),
                // проміжні стани: 'T' після незавершеного префікса починає слово заново
                arguments("TT", State.Q1),
                arguments("TET", State.Q1),
                arguments("TTE", State.Q2),
                arguments("TETES", State.Q3)
        );
    }
}
