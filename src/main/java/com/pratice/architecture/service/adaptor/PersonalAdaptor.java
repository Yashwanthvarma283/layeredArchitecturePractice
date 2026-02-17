package com.pratice.architecture.service.adaptor;


import lombok.Builder;

import java.time.LocalDate;

@Builder
public record PersonalAdaptor(
        String firstName,
        String lastName,
        LocalDate dob,
        String dept
) {
}
