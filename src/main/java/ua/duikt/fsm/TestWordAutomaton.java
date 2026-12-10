package ua.duikt.fsm;

/** Спільний інтерфейс автоматів, що шукають у рядку слово "TEST". */
public interface TestWordAutomaton {

    /** Обчислює наступний стан за поточним станом і прочитаним символом. */
    State next(State current, char symbol);

    /**
     * Подає на вхід автомата рядок посимвольно і повертає кінцевий стан.
     * Стан F означає, що слово "TEST" було у рядку.
     */
    default State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S;
        for (char symbol : input.toCharArray()) {
            state = next(state, symbol);
        }
        return state;
    }
}
