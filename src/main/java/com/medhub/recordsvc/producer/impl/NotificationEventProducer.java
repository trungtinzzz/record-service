package com.medhub.recordsvc.producer.impl;

import com.medhub.recordsvc.domain.event.Event;
import com.medhub.recordsvc.domain.event.NotificationEvent;
import com.medhub.recordsvc.producer.EventProducer;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component("notification-event-producer")
public class NotificationEventProducer extends EventProducer<NotificationEvent> {

  private static final String NOTIFICATION_PRODUCER_OUT = "notification-producer-out";

  @Override
  protected String withChannel() {
    return NOTIFICATION_PRODUCER_OUT;
  }

  @Override
  protected Event<NotificationEvent> buildEvent(NotificationEvent notificationEvent, String eventType) {
    return Event.<NotificationEvent>builder()
        .eventId(UUID.randomUUID().toString())
        .timestamp(LocalDateTime.now())
        .eventType(eventType)
        .data(notificationEvent)
        .build();
  }
}