package ru.netology.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.netology.dto.PersonResponse;
import ru.netology.dto.PersonsListResponse;
import ru.netology.entity.Person;
import ru.netology.service.AppService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AppController {
    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/persons/by-city")
    public ResponseEntity<PersonsListResponse> getPersons(@RequestParam("city") String city) {
        List<Person> personList = appService.getPersons(city);
        return responseListPerson(personList);
    }

    @GetMapping("/persons/by-age")
    public ResponseEntity<PersonsListResponse> getLessAge(@RequestParam("age") int age) {
        List<Person> personList = appService.getLessAge(age);
        return responseListPerson(personList);
    }

    @GetMapping("/persons/by-name-surname")
    public ResponseEntity<PersonsListResponse> getPersonsNameAndSurname(@RequestParam("name") String name, @RequestParam("surname") String surname) {
        List<Person> personList = appService.getPersonsNameAndSurname(name, surname);
        return responseListPerson(personList);
    }

    private ResponseEntity<PersonsListResponse> responseListPerson(List<Person> personList) {
        PersonsListResponse personsListResponse = new PersonsListResponse(new ArrayList<>());
        if (!personList.isEmpty()) {
            for (Person person : personList) {
                personsListResponse.persons().add(new PersonResponse(
                        person.getName(),
                        person.getSurname(),
                        person.getAge(),
                        person.getPhoneNumber(),
                        person.getCityOfLiving()
                ));
            }
            return ResponseEntity.ok(personsListResponse);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new PersonsListResponse(new ArrayList<>()));
    }
}
