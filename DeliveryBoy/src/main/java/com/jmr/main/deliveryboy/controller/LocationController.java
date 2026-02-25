package com.jmr.main.deliveryboy.controller;

import com.jmr.main.deliveryboy.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/location")
public class LocationController {
    @Autowired
    private LocationService locationService;
    @PostMapping("/update")
    public ResponseEntity<?> produceLocation() {
        locationService.produceLocation("(" + Math.round(Math.random()) + " , " + Math.round(Math.random()) + ")");
        return new ResponseEntity<>(Map.of("message", "location updated"), HttpStatus.OK);
    }

}
