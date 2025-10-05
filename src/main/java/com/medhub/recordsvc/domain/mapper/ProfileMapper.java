package com.medhub.recordsvc.domain.mapper;

import com.medhub.recordsvc.domain.event.PatientProfileEvent;
import com.medhub.recordsvc.entity.MedicalProfileEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

  @Mapping(target = "profileId", source = "id")
  PatientProfileEvent toPatientProfileEvent(MedicalProfileEntity entity);
}
