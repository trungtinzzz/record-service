package com.medhub.recordsvc.producer.impl;

import com.medhub.recordsvc.domain.event.Event;
import com.medhub.recordsvc.domain.event.PatientProfileEvent;
import com.medhub.recordsvc.producer.EventProducer;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component("patient-profile-event-producer")
public class PatientProfileEventProducer extends EventProducer<PatientProfileEvent> {

  private static final String PATIENT_PROFILE_EVENT = "patient-profile-event-producer-out";

  @Override
  protected String withChannel() {
    return PATIENT_PROFILE_EVENT;
  }

  @Override
  protected Event<PatientProfileEvent> buildEvent(PatientProfileEvent patientProfileEvent, String eventType) {
    return Event.<PatientProfileEvent>builder()
        .eventId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now())
        .eventType(eventType)
        .data(patientProfileEvent)
        .build();
  }
}
