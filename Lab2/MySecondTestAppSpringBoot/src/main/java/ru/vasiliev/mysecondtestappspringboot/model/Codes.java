package ru.vasiliev.mysecondtestappspringboot.model;

public enum Codes {
    SUCCESS("success"),
    FAILED("failed");

    private final String name;

    Codes(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}