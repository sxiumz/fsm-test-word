package ua.duikt.fsm;

/**
 * Виправлений автомат. Якщо в станах 1 і 2 очікуваний символ не прийшов,
 * але прийшов 'T', автомат переходить у стан 1, а не в S, бо цей 'T'
 * може бути початком нового слова "TEST" (наприклад, "TTEST", "TETEST").
 */
public class FixedAutomaton implements TestWordAutomaton {

    @Override
    public State next(State current, char symbol) {
        return switch (current) {
            case S  -> symbol == 'T' ? State.Q1 : State.S;
            case Q1 -> symbol == 'E' ? State.Q2 : restart(symbol);   // виправлено
            case Q2 -> symbol == 'S' ? State.Q3 : restart(symbol);   // виправлено
            case Q3 -> symbol == 'T' ? State.F  : State.S;
            case F  -> State.F;
        };
    }

    /** Повернення після невдалого збігу: символ 'T' одразу починає нове слово. */
    private static State restart(char symbol) {
        return symbol == 'T' ? State.Q1 : State.S;
    }
}
