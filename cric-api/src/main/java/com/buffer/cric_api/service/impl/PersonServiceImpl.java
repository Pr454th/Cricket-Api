package com.buffer.cric_api.service.impl;

import com.buffer.cric_api.collection.Person;
import com.buffer.cric_api.model.PersonRequest;
import com.buffer.cric_api.model.PersonResponse;
import com.buffer.cric_api.repository.PersonRepository;
import com.buffer.cric_api.service.PersonService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepository repository;

    @Override
    public PersonResponse addPerson(PersonRequest request) {
        Person person=Person.builder()
                .personId(request.getPersonId())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .age(request.getAge())
                .build();
        repository.save(person);

        PersonResponse response=new PersonResponse();
        BeanUtils.copyProperties(person, response);
        return response;
    }

    @Override
    public List<PersonResponse> findPersonByFirstName(String firstName) {
        List<Person> personList=repository.findByFirstNameStartsWith(firstName);

        List<PersonResponse> responses=personList.stream()
                .map(person->{
                    PersonResponse personResponse=PersonResponse.builder()
                            .personId(person.getPersonId())
                            .firstName(person.getFirstName())
                            .lastName(person.getLastName())
                            .age(person.getAge())
                            .build();

                    return personResponse;
                }).collect(Collectors.toList());
        return responses;
    }

    @Override
    public List<PersonResponse> findAll() {
        List<Person> people=repository.findAll();
        List<PersonResponse> personResponses=people.stream().map(person->{
            PersonResponse response=PersonResponse.builder()
                    .personId(person.getPersonId())
                    .firstName(person.getFirstName())
                    .lastName(person.getLastName())
                    .age(person.getAge())
                    .build();
            return response;
        }).toList();
        return personResponses;
    }

    @Override
    public List<PersonResponse> findAllByAge(Integer min, Integer max) {
        List<Person> persons=repository.findPersonByAgeBetween(min, max);
        List<PersonResponse> personResponses=persons.stream().map(person->{
            PersonResponse response=PersonResponse.builder()
                    .personId(person.getPersonId())
                    .firstName(person.getFirstName())
                    .lastName(person.getLastName())
                    .age(person.getAge())
                    .build();
            return response;
        }).toList();
        return personResponses;
    }
}
