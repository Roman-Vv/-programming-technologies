package ru.vasiliev.mysecondtestappspringboot.model;

public enum ErrorMessages {
    EMPTY(""),
    VALIDATION_ERROR("Ошибка валидации"),
    UNSUPPORTED_ERROR("Не поддерживаемая ошибка"),
    UNKNOWN_ERROR("Произошла непредвиденная ошибка");

    private final String name;

    ErrorMessages(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}