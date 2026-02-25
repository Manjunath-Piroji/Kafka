package com.jmr.main.deliveryboy.service;

import com.jmr.main.deliveryboy.constants.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LocationService {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public boolean produceLocation(String location) {
        kafkaTemplate.send(AppConstants.LOCATION_TOPIC_NAME, location);
        return true;
    }
}
