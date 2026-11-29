package ru.netology.entity.repositones;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.netology.entity.Person;

import java.util.ArrayList;
import java.util.List;

@Component
public class CommandLineApp {
    @PersistenceContext
    private EntityManager em;

//    @Override
//    @Transactional
//    public void run(String... args) throws Exception {
//
////        // СТАРТ: Добавление пользователя
////        List<Person> persons = new ArrayList<>();
////
////        persons.add(Person.builder()
////                .name("Diana")
////                .surname("Vagina")
////                .age(12)
////                .phone_number("79094552188")
////                .city_of_living("Preobrazhenskoe")
////                .build());
////
////        persons.add(Person.builder()
////                .name("Nikolay")
////                .surname("Polikaov")
////                .age(24)
////                .phone_number("79624552199")
////                .city_of_living("Kazan")
////                .build());
////
////        persons.add(Person.builder()
////                .name("Ivan")
////                .surname("Svinov")
////                .age(56)
////                .phone_number("79624552167")
////                .city_of_living("Kazan")
////                .build());
////
////        persons.forEach(em::persist);
////        // КОНЕЦ: Добавление пользователя
//
//        // СТАРТ: Поиск пользователей
//        String cityRequest = "Kazan";
//
//        List<Person> persons = em.createQuery(
//                """
//                        SELECT person FROM Person person WHERE city_of_living = :city ORDER BY person.city_of_living
//                        """, Person.class)
//                .setParameter("city", cityRequest).getResultList();
//
//        for (Person person : persons) {
//            System.out.println(person.getName());
//        }
//
//    }

//    @Override
    @Transactional
    public List<Person> getPersons(String city) throws Exception {
        String cityRequest = "Kazan";

        List<Person> persons = em.createQuery(
                        """
                                SELECT person FROM Person person WHERE city_of_living = :city ORDER BY person.city_of_living
                                """, Person.class)
                .setParameter("city", cityRequest).getResultList();

        for (Person person : persons) {
            System.out.println(person.getName());
        }

        return persons;
    }
}
