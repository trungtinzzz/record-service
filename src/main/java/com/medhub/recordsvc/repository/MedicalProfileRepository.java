package com.medhub.recordsvc.repository;

import com.medhub.recordsvc.entity.MedicalProfileEntity;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicalProfileRepository extends JpaRepository<MedicalProfileEntity, UUID> {

  boolean existsByPhoneNumberOrEmail(String phoneNumber, String email);

  List<MedicalProfileEntity> findByFullNameContainingIgnoreCase(@Param("fullName") String fullName);

  List<MedicalProfileEntity> findByPhoneNumberContaining(@Param("phoneNumber") String phoneNumber);

  List<MedicalProfileEntity> findByFullNameContainingIgnoreCaseAndPhoneNumberContaining(
      @Param("fullName") String fullName,
      @Param("phoneNumber") String phoneNumber);
}