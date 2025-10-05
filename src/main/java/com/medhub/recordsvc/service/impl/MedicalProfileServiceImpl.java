package com.medhub.recordsvc.service.impl;

import com.medhub.recordsvc.client.AuthServiceClient;
import com.medhub.recordsvc.domain.auth.CreateAuthProfileRequest;
import com.medhub.recordsvc.domain.event.PatientProfileEventType;
import com.medhub.recordsvc.domain.mapper.ProfileMapper;
import com.medhub.recordsvc.domain.medicalprofile.CreateMedicalProfileRequest;
import com.medhub.recordsvc.domain.medicalprofile.UpdateMedicalProfileRequest;
import com.medhub.recordsvc.entity.MedicalProfileEntity;
import com.medhub.recordsvc.exception.DomainException;
import com.medhub.recordsvc.exception.ErrorCode;
import com.medhub.recordsvc.producer.impl.PatientProfileEventProducer;
import com.medhub.recordsvc.repository.MedicalProfileRepository;
import com.medhub.recordsvc.service.MedicalProfileService;
import feign.FeignException.BadRequest;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Log4j2
@RequiredArgsConstructor
@Service
public class MedicalProfileServiceImpl implements MedicalProfileService {

  private final MedicalProfileRepository medicalProfileRepository;

  private final AuthServiceClient authServiceClient;

  private final ProfileMapper profileMapper;

  private final PatientProfileEventProducer patientProfileEventProducer;

  @Override
  public List<MedicalProfileEntity> searchMedicalProfile(String fullName, String phoneNumber) {
    if (StringUtils.hasText(fullName) && StringUtils.hasText(phoneNumber)) {
      return medicalProfileRepository.findByFullNameContainingIgnoreCaseAndPhoneNumberContaining(fullName, phoneNumber);
    } else if (StringUtils.hasText(fullName)) {
      return medicalProfileRepository.findByFullNameContainingIgnoreCase(fullName);
    } else if (StringUtils.hasText(phoneNumber)) {
      return medicalProfileRepository.findByPhoneNumberContaining(phoneNumber);
    } else {
      return medicalProfileRepository.findAll();
    }
  }

  @Override
  public MedicalProfileEntity getMedicalProfile(UUID id) {
    return medicalProfileRepository.findById(id).orElseThrow(() -> new DomainException(ErrorCode.MEDICAL_PROFILE_NOT_FOUND));
  }

  @Override
  public MedicalProfileEntity updateMedicalProfile(UUID id, UpdateMedicalProfileRequest medicalProfile) {
    var medicalProfileEntity = medicalProfileRepository.findById(id).orElseThrow(() -> new DomainException(ErrorCode.MEDICAL_PROFILE_NOT_FOUND));

    medicalProfileEntity.setMedicalNotes(medicalProfile.getMedicalNotes());
    medicalProfileEntity.setHeight(medicalProfile.getHeight());
    medicalProfileEntity.setWeight(medicalProfile.getWeight());
    medicalProfileEntity.setBloodType(medicalProfile.getBloodType());

    var updatedEntity = medicalProfileRepository.save(medicalProfileEntity);

    patientProfileEventProducer.publishEvent(profileMapper.toPatientProfileEvent(updatedEntity),
        PatientProfileEventType.PATIENT_PROFILE_UPDATED.toString());

    return updatedEntity;
  }

  @Override
  public MedicalProfileEntity createMedicalProfile(CreateMedicalProfileRequest medicalProfile) {
    var existedMedicalProfile = medicalProfileRepository.existsByPhoneNumberOrEmail(medicalProfile.getPhoneNumber(), medicalProfile.getEmail());
    if (existedMedicalProfile) {
      log.error("Failed to create medical profile with existed phone number or email");
      throw new DomainException(ErrorCode.MEDICAL_PROFILE_WITH_PHONE_NUMBER_OR_EMAIL_EXISTED);
    }

    var medicalProfileEntity = MedicalProfileEntity.builder()
        .id(UUID.fromString(createAuthProfile(medicalProfile)))
        .email(medicalProfile.getEmail())
        .fullName(medicalProfile.getFullName())
        .dateOfBirth(medicalProfile.getDateOfBirth())
        .phoneNumber(medicalProfile.getPhoneNumber())
        .build();

    var savedEntity = medicalProfileRepository.save(medicalProfileEntity);

    patientProfileEventProducer.publishEvent(profileMapper.toPatientProfileEvent(savedEntity),
        PatientProfileEventType.PATIENT_PROFILE_CREATED.toString());

    return savedEntity;
  }

  @Override
  public void deleteMedicalProfile(UUID id) {
    medicalProfileRepository.deleteById(id);
  }

  private String createAuthProfile(CreateMedicalProfileRequest medicalProfile) {
    try {
      var authProfile = authServiceClient.createAuthProfile(
          CreateAuthProfileRequest.builder()
              .email(medicalProfile.getEmail())
              .fullName(medicalProfile.getFullName())
              .role("PATIENT")
              .build()
      );
      return authProfile.getId();
    } catch (BadRequest e) {
      throw new DomainException(ErrorCode.MEDICAL_PROFILE_WITH_PHONE_NUMBER_OR_EMAIL_EXISTED);
    }
  }
}
