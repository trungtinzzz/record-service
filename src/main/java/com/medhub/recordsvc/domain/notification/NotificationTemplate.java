package com.medhub.recordsvc.domain.notification;

import lombok.Getter;

// {recipient}_{use_case}_{channel}
@Getter
public enum NotificationTemplate {
  PATIENT_APPOINTMENT_BOOKED_EMAIL("appointment-booked"),
  PATIENT_WELCOME_EMAIL("welcome-email"),
  PATIENT_CHECKUP_COMPLETE_EMAIL("checkup-complete"),
  PATIENT_CHECKUP_RESULT_EMAIL("checkup-result"),
  PATIENT_PRESCRIPTION_DETAILS_EMAIL("prescription-details"),
  PATIENT_PRESCRIPTION_STATUS_EMAIL("prescription-status"),
  PATIENT_CURRENT_QUEUE_NUMBER_EMAIL("current-queue-number"),
  PATIENT_NEXT_QUEUE_NUMBER_EMAIL("next-queue-number"),
  PATIENT_TURN_EMAIL("patient-turn");

  private final String templateName;

  NotificationTemplate(String templateName) {
    this.templateName = templateName;
  }

}
