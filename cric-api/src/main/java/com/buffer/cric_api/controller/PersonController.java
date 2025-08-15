package com.buffer.cric_api.controller;

import com.buffer.cric_api.model.PersonRequest;
import com.buffer.cric_api.model.PersonResponse;
import com.buffer.cric_api.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    private PersonService service;

    @PostMapping
    public ResponseEntity<PersonResponse> addPerson(@RequestBody PersonRequest request){
        PersonResponse response=service.addPerson(request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<PersonResponse>> getPeopleByFirstName(@RequestParam("name") String firstName){
        List<PersonResponse> personResponses=service.findPersonByFirstName(firstName);

        return new ResponseEntity<>(personResponses, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<PersonResponse>> getAllPeople(){
        List<PersonResponse> persons=service.findAll();

        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    @GetMapping("/age")
    public ResponseEntity<List<PersonResponse>> findPeopleByAge(@RequestParam("min") Integer min, @RequestParam("max") Integer max){
        List<PersonResponse> persons=service.findAllByAge(min, max);

        return new ResponseEntity<>(persons, HttpStatus.OK);
    }
}
