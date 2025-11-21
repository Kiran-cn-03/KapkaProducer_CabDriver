package com.practice.kafkaproducer_cabdriver.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class DriverLocationService {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void updateDriverLocation(String driverLocation) {
        kafkaTemplate.send("cab_location", driverLocation);
    }

}
