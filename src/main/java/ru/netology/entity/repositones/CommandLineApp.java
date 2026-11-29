package ru.netology.entity.repositones;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import ru.netology.entity.Person;

import java.util.List;

@Component
public class CommandLineApp {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public List<Person> getPersons(String city) {
        return em.createQuery("""
                SELECT person FROM Person person WHERE city_of_living = :city ORDER BY person.city_of_living
                """, Person.class)
            .setParameter("city", city).getResultList();
    }
}
