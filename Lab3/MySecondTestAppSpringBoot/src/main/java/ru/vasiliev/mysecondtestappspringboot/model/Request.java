package ru.vasiliev.mysecondtestappspringboot.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class Request {

    // Обязательно, до 32 символов (проверяем на пустоту)
    @NotBlank(message = "uid не может быть пустым")
    private String uid;

    // Обязательно, до 32 символов
    @NotBlank(message = "operationUid не может быть пустым")
    private String operationUid;

    // Необязательно
    private Systems systemName;

    // Обязательно
    @NotBlank(message = "systemTime не может быть пустым")
    private String systemTime;

    // Необязательно
    private String source;

    // Обязательно, минимум 1, максимум 100000
    @NotNull(message = "communicationId не может быть пустым")
    @Min(value = 1, message = "communicationId должен быть не меньше 1")
    @Max(value = 100000, message = "communicationId должен быть не больше 100000")
    private int communicationId;

    // Необязательно
    private int templateId;
    private int productCode;
    private int smsCode;
    private long requestTime;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName='" + systemName + '\'' +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}