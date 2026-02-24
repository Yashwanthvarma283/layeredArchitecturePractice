package com.pratice.architecture.service.models;

import lombok.Builder;

import java.time.LocalDate;


@Builder
public record PersonalInfoModel(
        String firstName,
        String lastName,
        LocalDate dob,
        String dept
) {
}
