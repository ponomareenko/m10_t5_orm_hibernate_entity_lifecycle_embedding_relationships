package ru.netology.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.netology.entity.Person;
import ru.netology.service.AppService;

import java.util.List;

@Controller
public class AppController {
    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/persons/by-city")
    public ResponseEntity<String> getPersons(@RequestParam("city") String city) {
        List<Person> personList = appService.getPersons(city);
        if (!personList.isEmpty()) {
            StringBuilder personTest = new StringBuilder();
            for (Person person : personList) {
                personTest.append(person.getName());
            }

            return ResponseEntity.ok(personTest.toString());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Пользователей из города " + city + " нет!");
    }
}
