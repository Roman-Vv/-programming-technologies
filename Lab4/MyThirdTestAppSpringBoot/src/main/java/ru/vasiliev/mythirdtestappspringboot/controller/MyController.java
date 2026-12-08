package ru.vasiliev.mythirdtestappspringboot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.vasiliev.mythirdtestappspringboot.model.Request;

@Slf4j
@RestController
public class MyController {

    @PostMapping("/feedback")
    public void feedback(@RequestBody Request request) {
        long currentTime = System.currentTimeMillis();
        long timeDiff = currentTime - request.getRequestTime();

        log.info("Сервис 2 получил запрос. Время, прошедшее с момента обработки в Сервисе 1: {} ms", timeDiff);
        log.info("Request data: {}", request);
    }
}