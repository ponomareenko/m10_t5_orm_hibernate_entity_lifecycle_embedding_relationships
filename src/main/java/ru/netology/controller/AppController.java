package ru.netology.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ru.netology.dto.CreatePersonRequest;
import ru.netology.dto.PersonResponse;
import ru.netology.dto.PersonsListResponse;
import ru.netology.dto.UpdatePersonRequest;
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

    @PostMapping("/persons")
    public ResponseEntity<Person> addPerson(@RequestBody CreatePersonRequest createPersonRequest) {
        return ResponseEntity.ok(appService.addPerson(
                createPersonRequest.name(),
                createPersonRequest.surname(),
                createPersonRequest.age(),
                createPersonRequest.phoneNumber(),
                createPersonRequest.cityOfLiving()));
    }

    @PatchMapping("/persons/by-name-surname")
    public ResponseEntity<Person> updatePerson(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname,
            @RequestParam("age") int age,
            @RequestBody UpdatePersonRequest updatePersonRequest) {
        return ResponseEntity.ok(appService.updatePerson(
                name,
                surname,
                age,
                updatePersonRequest.phoneNumber(),
                updatePersonRequest.cityOfLiving()));
    }

    @DeleteMapping("/persons/by-name-surname")
    public ResponseEntity<String> deletePerson(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname,
            @RequestParam("age") int age) {
        if (appService.deletePerson(name, surname, age)) {
            return ResponseEntity.ok("Успешно удален, пользователь " + name + " " + surname + " " + age);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ошибка! Не удален пользователь " + name + " " + surname + " " + age);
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
