package co.com.bancolombia.api.exceptionHandler;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum CustomResponses {

    BASIC_VALIDATION_ERROR(400, "DISP-DISBURSER-validate_disbursement-B400", "Basic validation error at disburser");

    private final Integer httpStatus;
    private final String responseCode;
    private final String message;
}
