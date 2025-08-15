package com.buffer.cric_api.service;

import com.buffer.cric_api.model.PersonRequest;
import com.buffer.cric_api.model.PersonResponse;

import java.util.List;

public interface PersonService {
    PersonResponse addPerson(PersonRequest request);

    List<PersonResponse> findPersonByFirstName(String firstName);

    List<PersonResponse> findAll();

    List<PersonResponse> findAllByAge(Integer min, Integer max);
}
