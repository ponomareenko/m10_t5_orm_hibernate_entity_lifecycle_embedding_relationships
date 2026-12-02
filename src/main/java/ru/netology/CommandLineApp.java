package ru.netology;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;
import ru.netology.entity.repositories.PersonRepository;

import java.util.List;

@Repository
public class CommandLineApp {
    @PersistenceContext
    private EntityManager em;

    @Autowired
    PersonRepository personRepository;

    @Transactional
    public List<Person> getPersonsByCity(String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @Transactional
    public List<Person> getPersonsByLessAge(int age) {
        return personRepository.findByAgeBetweenOrderByAge(0, age);
    }

    @Transactional
    public List<Person> getPersonsByNameAndSurname(String name, String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }
}
