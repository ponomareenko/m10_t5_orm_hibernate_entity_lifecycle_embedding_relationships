package ru.netology;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;
import ru.netology.entity.repositories.PersonRepository;

import java.util.List;
import java.util.NoSuchElementException;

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
        return personRepository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @Transactional
    public List<Person> getPersonsByNameAndSurname(String name, String surname) {
        return personRepository.findByNameAndSurname(name, surname);
    }

    @Transactional
    public Person addPerson(
            String name,
            String surname,
            int age,
            String phoneNumber,
            String cityOfLiving
    ) {
        var newPerson = Person.builder()
                .name(name)
                .surname(surname)
                .age(age)
                .phoneNumber(phoneNumber)
                .cityOfLiving(cityOfLiving)
                .build();

        return personRepository.save(newPerson);
    }

    @Transactional
    public Person updatePerson(
            String name,
            String surname,
            int age,
            String phoneNumber,
            String cityOfLiving
    ) {
        var updatablePerson = personRepository.findFirst1ByNameAndSurnameAndAge(name, surname, age)
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));

        updatablePerson.setPhoneNumber(phoneNumber);
        updatablePerson.setCityOfLiving(cityOfLiving);

        return updatablePerson;
    }

    @Transactional
    public boolean deletePerson(
            String name,
            String surname,
            int age
    ) {
        long deleted = personRepository.deleteByNameAndSurnameAndAge(name, surname, age);

        return deleted == 1;
    }
}
