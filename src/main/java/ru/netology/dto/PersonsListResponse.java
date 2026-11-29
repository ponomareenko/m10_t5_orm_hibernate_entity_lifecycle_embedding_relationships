package ru.netology.dto;

import ru.netology.entity.Person;

import java.util.List;

public record PersonsListResponse(List<PersonResponse> personsResponses) {
}

//public record PersonsListResponse(List<Person> personList) {
//}
