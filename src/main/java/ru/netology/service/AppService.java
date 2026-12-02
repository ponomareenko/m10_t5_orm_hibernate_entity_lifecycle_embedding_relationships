package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.entity.Person;
import ru.netology.CommandLineApp;

import java.util.List;

@Service
public class AppService {
    private final CommandLineApp commandLineApp;

    public AppService(CommandLineApp commandLineApp) {
        this.commandLineApp = commandLineApp;
    }

    public List<Person> getPersons(String city) {
        try {
            return commandLineApp.getPersonsByCity(city);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Person> getLessAge(int age) {
        try {
            return commandLineApp.getPersonsByLessAge(age);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Person> getPersonsNameAndSurname(String name, String surname) {
        try {
            return commandLineApp.getPersonsByNameAndSurname(name, surname);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Person addPerson(
            String name,
            String surname,
            int age,
            String phoneNumber,
            String cityOfLiving
    ) {
        try {
            return commandLineApp.addPerson(name, surname, age, phoneNumber, cityOfLiving);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Person updatePerson(
            String name,
            String surname,
            int age,
            String phoneNumber,
            String cityOfLiving
    ) {
        try {
            return commandLineApp.updatePerson(name, surname, age, phoneNumber, cityOfLiving);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deletePerson(
            String name,
            String surname,
            int age
    ) {
        try {
            return commandLineApp.deletePerson(name, surname, age);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
