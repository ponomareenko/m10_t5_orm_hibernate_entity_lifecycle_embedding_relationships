package ru.netology.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "persons")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@IdClass(Person.class)
public class Person {
    @Id
    @Column(length = 15)
    private String name;

    @Id
    @Column(length = 30)
    private String surname;

    @Id
    @Column(nullable = false)
    private int age;

    @Column(length = 11, nullable = false)
    private String phone_number;

    @Column(length = 90)
    private String city_of_living;
}
