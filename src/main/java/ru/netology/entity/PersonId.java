package ru.netology.entity;

import java.io.Serializable;

public record PersonId(String name, String surname, int age)
        implements Serializable {
}
