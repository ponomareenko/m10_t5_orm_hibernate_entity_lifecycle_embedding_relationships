package ru.netology.dto;

import java.util.List;

public record PersonsListResponse(List<PersonResponse> persons) {
}
