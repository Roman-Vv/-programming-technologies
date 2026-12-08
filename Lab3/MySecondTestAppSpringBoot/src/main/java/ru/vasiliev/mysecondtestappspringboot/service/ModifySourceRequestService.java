package ru.vasiliev.mysecondtestappspringboot.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.vasiliev.mysecondtestappspringboot.model.Request;

@Service
@Qualifier("ModifySourceRequestService")
public class ModifySourceRequestService implements ModifyRequestService {

    @Override
    public void modify(Request request) {
        // 1. Меняем source
        request.setSource("From Service 1");

        // 2. Фиксируем время отправки
        request.setRequestTime(System.currentTimeMillis());

        // 3. Готовим запрос
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Request> entity = new HttpEntity<>(request, headers);

        // 4. Отправляем
        String url = "http://localhost:8084/feedback";
        restTemplate.postForEntity(url, entity, String.class);
    }
}