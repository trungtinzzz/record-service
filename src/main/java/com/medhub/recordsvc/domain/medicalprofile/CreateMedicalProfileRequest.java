package com.medhub.recordsvc.domain.medicalprofile;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateMedicalProfileRequest {
  @NotBlank(message = "Patient's name is required")
  private String fullName;
  @NotNull(message = "Date of birth is required")
  @JsonFormat(pattern = "dd/MM/yyyy")
  private LocalDate dateOfBirth;
  @Size(max = 10, min = 10, message = "Phone number requires 10 digits")
  private String phoneNumber;
  @NotBlank(message = "Email is required")
  @Email(message = "Invalid email format")
  private String email;
}