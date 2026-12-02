package ru.netology.entity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByCityOfLiving(String cityOfLiving);

    List<Person> findByAgeBetweenOrderByAge(int min, int max);

    List<Person> findByNameAndSurname(String name, String surname);
}
