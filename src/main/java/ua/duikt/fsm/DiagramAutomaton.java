package ua.duikt.fsm;

/**
 * Автомат, реалізований точно за діаграмою із завдання.
 * Містить дефект: після невдалого збігу перехід завжди виконується
 * в стан S, навіть якщо поточний символ 'T' може почати нове слово.
 */
public class DiagramAutomaton implements TestWordAutomaton {

    @Override
    public State next(State current, char symbol) {
        return switch (current) {
            case S  -> symbol == 'T' ? State.Q1 : State.S;   // !T -> S
            case Q1 -> symbol == 'E' ? State.Q2 : State.S;   // !E -> S
            case Q2 -> symbol == 'S' ? State.Q3 : State.S;   // !S -> S
            case Q3 -> symbol == 'T' ? State.F  : State.S;   // !T -> S
            case F  -> State.F;                              // *  -> F
        };
    }
}
