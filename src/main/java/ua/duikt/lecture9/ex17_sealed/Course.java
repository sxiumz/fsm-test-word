package ua.duikt.lecture9.ex17_sealed;

public sealed class Course permits Math, Physics {
    // Код класу
    public String title() {
        return "Курс";
    }
}

final class Math extends Course {
    // Код класу
    @Override
    public String title() {
        return "Математика";
    }
}

final class Physics extends Course {
    // Код класу
    @Override
    public String title() {
        return "Фізика";
    }
}
