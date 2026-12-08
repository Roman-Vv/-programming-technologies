package ru.vasiliev.mysecondtestappspringboot.service;

import org.springframework.validation.BindingResult;
import ru.vasiliev.mysecondtestappspringboot.exception.UnsupportedCodeException;
import ru.vasiliev.mysecondtestappspringboot.exception.ValidationFailedException;

public interface ValidationService {
    void isValid(BindingResult bindingResult) throws ValidationFailedException, UnsupportedCodeException;
}