package com.medhub.recordsvc.domain.notification;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationData {
  private String content;
  private String title;
  private Map<String, String> context;
}
