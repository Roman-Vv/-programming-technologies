package ru.vasiliev.mysecondtestappspringboot.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import ru.vasiliev.mysecondtestappspringboot.exception.UnsupportedCodeException;
import ru.vasiliev.mysecondtestappspringboot.exception.ValidationFailedException;

@Service
public class RequestValidationService implements ValidationService {

    @Override
    public void isValid(BindingResult bindingResult) throws ValidationFailedException, UnsupportedCodeException {
        // Если есть ошибки валидации (например, пустой uid), выбрасываем исключение
        if (bindingResult.hasErrors()) {
            throw new ValidationFailedException(bindingResult.getFieldError().toString());
        }
    }
}