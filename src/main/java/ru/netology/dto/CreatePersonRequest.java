package ru.netology.dto;

public record CreatePersonRequest(String name, String surname, int age, String phoneNumber, String cityOfLiving) {
}
