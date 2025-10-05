package com.medhub.recordsvc.domain.event;

import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientProfileEvent {

  private UUID profileId;
  private String fullName;
  private String email;
  private String phoneNumber;
  private LocalDate dateOfBirth;
  private String bloodType;
  private Double height;
  private Double weight;
  private String medicalNotes;
}