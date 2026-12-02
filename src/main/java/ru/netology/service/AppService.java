package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.entity.Person;
import ru.netology.entity.repositones.CommandLineApp;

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
}
