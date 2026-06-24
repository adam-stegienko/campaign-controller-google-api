package com.adam_stegienko.campaign_controller_google_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = {"com.adam_stegienko.campaign_controller_google_api"})
@EnableScheduling
public class CampaignControllerGoogleApi {

  public static void main(String[] args) {
    SpringApplication.run(CampaignControllerGoogleApi.class, args);
  }

}
