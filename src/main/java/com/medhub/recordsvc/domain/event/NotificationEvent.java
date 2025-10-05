package com.medhub.recordsvc.domain.event;

import com.medhub.recordsvc.domain.notification.NotificationChannel;
import com.medhub.recordsvc.domain.notification.NotificationData;
import com.medhub.recordsvc.domain.notification.NotificationTemplate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {

  private UUID recipientId;
  private NotificationTemplate template;
  private NotificationChannel channel;
  private NotificationData data;
}