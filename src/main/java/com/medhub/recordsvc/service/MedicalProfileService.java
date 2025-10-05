package com.medhub.recordsvc.service;

import com.medhub.recordsvc.domain.medicalprofile.CreateMedicalProfileRequest;
import com.medhub.recordsvc.domain.medicalprofile.UpdateMedicalProfileRequest;
import com.medhub.recordsvc.entity.MedicalProfileEntity;
import java.util.List;
import java.util.UUID;

public interface MedicalProfileService {
  List<MedicalProfileEntity> searchMedicalProfile(String fullName, String phoneNumber);
  MedicalProfileEntity getMedicalProfile(UUID id);
  MedicalProfileEntity updateMedicalProfile(UUID id, UpdateMedicalProfileRequest medicalProfile);
  MedicalProfileEntity createMedicalProfile(CreateMedicalProfileRequest medicalProfile);
  void deleteMedicalProfile(UUID id);
}
