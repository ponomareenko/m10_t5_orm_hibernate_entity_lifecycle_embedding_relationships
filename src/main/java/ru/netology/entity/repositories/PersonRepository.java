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

    @Query(value = "SELECT * FROM persons WHERE city_of_living = :cityOfLiving",
            nativeQuery = true)
    List<Person> findByCityOfLiving(@Param("cityOfLiving") String cityOfLiving);

    @Query(value = "SELECT * FROM persons WHERE age < :age ORDER BY age",
            nativeQuery = true)
    List<Person> findByAgeLessThanOrderByAgeAsc(@Param("age") int age);

    @Query(value = "SELECT * FROM persons WHERE name = :name AND surname = :surname",
            nativeQuery = true)
    List<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);

    @Query(value = "SELECT * FROM persons WHERE name = :name AND surname = :surname AND age = :age LIMIT 1",
            nativeQuery = true)
    Optional<Person> findFirst1ByNameAndSurnameAndAge(@Param("name") String name, @Param("surname") String surname, @Param("age") int age);

    @Modifying
    @Query(value = "DELETE FROM persons WHERE name = :name AND surname = :surname AND age = :age",
            nativeQuery = true)
    int deleteByNameAndSurnameAndAge(@Param("name") String name, @Param("surname") String surname, @Param("age") int age);
}
