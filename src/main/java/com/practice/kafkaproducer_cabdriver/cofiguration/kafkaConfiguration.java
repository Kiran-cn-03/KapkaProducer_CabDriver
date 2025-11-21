package com.practice.kafkaproducer_cabdriver.cofiguration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class kafkaConfiguration {

    public NewTopic topic() {
        return TopicBuilder.name("cab_location").build();
    }
}
