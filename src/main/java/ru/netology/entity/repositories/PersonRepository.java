package ru.netology.entity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;
import ru.netology.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {
    List<Person> findByCityOfLiving(String cityOfLiving);

    List<Person> findByAgeBetweenOrderByAge(int min, int max);

    List<Person> findByNameAndSurname(String name, String surname);

    Optional<Person> findFirst1ByNameAndSurnameAndAge(String name, String surname, int age);

    long deleteByNameAndSurnameAndAge(String name, String surname, int age);
}
