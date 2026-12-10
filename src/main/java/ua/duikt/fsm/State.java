package ua.duikt.fsm;

/**
 * Стани скінченного автомата для пошуку слова "TEST".
 * S  – початковий стан (нічого не знайдено);
 * Q1 – прочитано "T";
 * Q2 – прочитано "TE";
 * Q3 – прочитано "TES";
 * F  – слово "TEST" знайдено (кінцевий стан).
 */
public enum State {
    S("S"), Q1("1"), Q2("2"), Q3("3"), F("F");

    private final String label;

    State(String label) {
        this.label = label;
    }

    /** Позначення стану, як на діаграмі: S, 1, 2, 3, F. */
    @Override
    public String toString() {
        return label;
    }
}
