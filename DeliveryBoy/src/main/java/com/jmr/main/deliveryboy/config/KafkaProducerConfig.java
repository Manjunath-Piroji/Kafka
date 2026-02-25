package com.jmr.main.deliveryboy.config;

import com.jmr.main.deliveryboy.constants.AppConstants;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaProducerConfig {
    @Bean
    public NewTopic newTopic() {
        return TopicBuilder.name(AppConstants.LOCATION_TOPIC_NAME).build();
    }
}
