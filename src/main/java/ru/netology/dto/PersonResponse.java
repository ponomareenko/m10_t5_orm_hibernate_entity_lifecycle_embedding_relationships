package ru.netology.dto;

public record PersonResponse(long id, String name, String surname, int age, String phone_number, String city_of_living) {
}
