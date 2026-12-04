package ru.netology.entity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.entity.Person;
import ru.netology.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    @Query("SELECT p FROM Person p WHERE p.cityOfLiving = :cityOfLiving")
    List<Person> findByCityOfLiving(@Param("cityOfLiving") String cityOfLiving);

    @Query("SELECT p FROM Person p WHERE p.age > :min AND p.age < :max ORDER BY p.age")
    List<Person> findByAgeBetweenOrderByAge(@Param("min") int min, @Param("max") int max);

    @Query("SELECT p FROM Person p WHERE p.name = :name AND p.surname = :surname")
    List<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);

    @Query("SELECT p FROM Person p WHERE p.name = :name AND p.surname = :surname AND p.age = :age LIMIT 1")
    Optional<Person> findFirst1ByNameAndSurnameAndAge(@Param("name") String name, @Param("surname") String surname, @Param("age") int age);

    @Modifying
    @Query("DELETE FROM Person p WHERE p.name = :name AND p.surname = :surname AND p.age = :age")
    int deleteByNameAndSurnameAndAge(@Param("name") String name, @Param("surname") String surname, @Param("age") int age);
}
