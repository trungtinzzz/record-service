package com.medhub.recordsvc.domain.medicalprofile;

import lombok.Getter;

@Getter
public class UpdateMedicalProfileRequest {

  String bloodType;
  Double weight;
  Double height;
  String medicalNotes;
}
