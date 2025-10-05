package com.medhub.recordsvc.exception;

import com.medhub.recordsvc.domain.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Log4j2
@RestControllerAdvice
public class ExceptionHandler {

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
  public Map<String, Object> onMethodArgumentNotValidException(
      HttpServletRequest request,
      MethodArgumentNotValidException e) {

    log.error(
        "method: onMethodArgumentNotValidException, endpoint: {}, queryString: {}",
        request.getRequestURI(),
        request.getQueryString(),
        e);

    Map<String, Object> response = new HashMap<>();
    response.put("status", HttpStatus.BAD_REQUEST.value());
    response.put("error", "Validation Failed");
    response.put("code", ErrorCode.VALIDATION_FAILED.getCode());
    response.put("message", ErrorCode.VALIDATION_FAILED.getMessage());

    return response;
  }

  @org.springframework.web.bind.annotation.ExceptionHandler(DomainException.class)
  public ResponseEntity<ErrorResponse> handleDomainException(DomainException ex) {
    log.info("Domain exception occurred: {}", ex.getMessage());

    ErrorResponse errorResponse = ErrorResponse.builder()
        .status(HttpStatus.BAD_REQUEST.value())
        .error("Domain Error")
        .code(ex.getErrorCode().getCode())
        .message(ex.getErrorCode().getMessage())
        .build();

    return ResponseEntity.badRequest().body(errorResponse);
  }

  @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleException(Exception ex) {
    log.error("Unexpected error occurred: {}", ex.getMessage(), ex);

    ErrorResponse errorResponse = ErrorResponse.builder()
        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
        .error("Internal Server Error")
        .code(ErrorCode.INTERNAL_SERVER_ERROR.getCode())
        .message("An unexpected error occurred. Please try again later.")
        .build();

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
  }
}
