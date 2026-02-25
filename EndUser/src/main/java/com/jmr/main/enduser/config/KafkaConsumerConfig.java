package com.jmr.main.enduser.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConsumerConfig {

    @KafkaListener(topics = "update-location-topic", groupId = "group-1")
    public void consumerLocation(String location){
        System.out.println(location);
    }
}
