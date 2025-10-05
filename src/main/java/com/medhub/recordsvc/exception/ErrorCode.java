package com.medhub.recordsvc.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

  // Medical Records
  MEDICAL_PROFILE_NOT_FOUND("MED001", "Medical profile not found"),
  MEDICAL_PROFILE_WITH_PHONE_NUMBER_OR_EMAIL_EXISTED("MED002", "Medical profile with phone number or email already exists"),

  // System
  INTERNAL_SERVER_ERROR("SYS001", "Internal Server Error"),
  VALIDATION_FAILED("SYS002", "Validation failed");

  private final String code;
  private final String message;

  ErrorCode(String code, String message) {
    this.code = code;
    this.message = message;
  }
}