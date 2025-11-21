package com.practice.kafkaproducer_cabdriver.controllers;

import com.practice.kafkaproducer_cabdriver.service.DriverLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/driverLocation")
public class DriverLocation {

    @Autowired
    private DriverLocationService driverLocationService;

    @PutMapping("/update")
    public ResponseEntity updateLocation() throws InterruptedException {
        int range = 100;
        while(range > 0) {
            driverLocationService.updateDriverLocation(Math.random()+":"+Math.random());
            Thread.sleep(1000);
            range--;
        }
        return new ResponseEntity<>(Map.of("Message","Location Updated"), HttpStatus.OK);
    }
}
