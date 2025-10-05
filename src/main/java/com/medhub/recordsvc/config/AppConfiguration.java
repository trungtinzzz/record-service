package com.medhub.recordsvc.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@EnableFeignClients(basePackages = "com.medhub.recordsvc.client")
@Configuration
public class AppConfiguration {

}
