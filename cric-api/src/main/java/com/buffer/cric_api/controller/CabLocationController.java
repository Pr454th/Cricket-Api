package com.buffer.cric_api.controller;

import com.buffer.cric_api.service.impl.CabLocationService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/location")
@Log4j2
public class CabLocationController {
    @Autowired
    private CabLocationService service;

    @PostMapping
    public ResponseEntity<Map> updateLocation(){
        IntStream.range(0, 100).forEach(
                x->{
                    String location = Math.random()+", "+Math.random();
                    System.out.println(location);
                    service.updateLocation(location);
                    try{
                        Thread.sleep(1000);
                    }
                    catch (Exception e){
                        log.info("[ Exception ]" + e.toString());
                    }
                }
        );
        return new ResponseEntity<>(Map.of("message", "location updated"), HttpStatus.OK);
    }
}
