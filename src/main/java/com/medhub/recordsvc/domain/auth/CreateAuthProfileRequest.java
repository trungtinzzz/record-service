package com.medhub.recordsvc.domain.auth;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateAuthProfileRequest {
  private String email;
  private String role;
  private String fullName;
}
