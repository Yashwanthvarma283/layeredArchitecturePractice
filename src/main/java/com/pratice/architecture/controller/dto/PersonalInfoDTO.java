package com.pratice.architecture.controller.dto;

import java.time.LocalDate;

public record PersonalInfoDTO(
        String firstName,
        String lastName,
        LocalDate dob,
        String dept
) {
}
