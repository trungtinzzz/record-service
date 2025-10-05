package com.medhub.recordsvc.controller;

import com.medhub.recordsvc.domain.medicalprofile.CreateMedicalProfileRequest;
import com.medhub.recordsvc.domain.medicalprofile.UpdateMedicalProfileRequest;
import com.medhub.recordsvc.entity.MedicalProfileEntity;
import com.medhub.recordsvc.service.MedicalProfileService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/medical-profile")
@Validated
public class MedicalProfileController {

  private final MedicalProfileService medicalProfileService;

  @GetMapping("/search")
  public ResponseEntity<List<MedicalProfileEntity>> searchMedicalProfile(
      @RequestParam(required = false) String fullName,
      @RequestParam(required = false) String phoneNumber) {
    List<MedicalProfileEntity> profiles = medicalProfileService.searchMedicalProfile(fullName, phoneNumber);
    return ResponseEntity.ok(profiles);
  }

  @GetMapping("/me")
  public ResponseEntity<MedicalProfileEntity> getMedicalProfileMe(@RequestHeader("X-User-Id") UUID userId) {
    MedicalProfileEntity profile = medicalProfileService.getMedicalProfile(userId);
    return ResponseEntity.ok(profile);
  }

  @PutMapping("/me")
  public ResponseEntity<MedicalProfileEntity> updateMedicalProfileMe(@RequestHeader("X-User-Id") UUID userId,
      @Valid @RequestBody UpdateMedicalProfileRequest request) {
    MedicalProfileEntity profile = medicalProfileService.updateMedicalProfile(userId, request);
    return ResponseEntity.ok(profile);
  }

  @GetMapping("/{id}")
  public ResponseEntity<MedicalProfileEntity> getMedicalProfile(@PathVariable UUID id) {
    MedicalProfileEntity profile = medicalProfileService.getMedicalProfile(id);
    return ResponseEntity.ok(profile);
  }

  @PostMapping
  public ResponseEntity<MedicalProfileEntity> createMedicalProfile(@Valid @RequestBody CreateMedicalProfileRequest request) {
    MedicalProfileEntity profile = medicalProfileService.createMedicalProfile(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(profile);
  }

  @PutMapping("/{id}")
  public ResponseEntity<MedicalProfileEntity> updateMedicalProfile(@PathVariable UUID id, @Valid @RequestBody UpdateMedicalProfileRequest request) {
    MedicalProfileEntity profile = medicalProfileService.updateMedicalProfile(id, request);
    return ResponseEntity.ok(profile);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteMedicalProfile(@PathVariable UUID id) {
    medicalProfileService.deleteMedicalProfile(id);
    return ResponseEntity.noContent().build();
  }
}
