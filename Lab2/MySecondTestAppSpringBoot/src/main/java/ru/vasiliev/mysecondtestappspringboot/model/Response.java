package ru.vasiliev.mysecondtestappspringboot.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {
    private String uid;
    private String operationUid;
    private String systemTime;
    private Codes code;              // Изменили тип
    private ErrorCodes errorCode;    // Изменили тип
    private ErrorMessages errorMessage; // Изменили тип
}