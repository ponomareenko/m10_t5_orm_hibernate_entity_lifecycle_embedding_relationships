package ru.netology.entity;

import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 15)
    private String name;

    @Column(length = 30)
    private String surname;

    @Column(nullable = false)
//    @Check(constraints = "age BETWEEN 0 AND 100") // TODO: Нужно проверить
    private int age;

    @Column(length = 11, nullable = false)
    private String phone_number;

    @Column(length = 90)
    private String city_of_living;
}
