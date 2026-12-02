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
        // Старый
//        return em.createQuery("""
//                SELECT person FROM Person person WHERE cityOfLiving = :city ORDER BY person.cityOfLiving
//                """, Person.class)
//            .setParameter("city", city).getResultList();

        return personRepository.findByCityOfLiving(city);
    }
}
