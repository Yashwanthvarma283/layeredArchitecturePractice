package com.pratice.architecture.service.adaptor;

import lombok.Builder;

@Builder
public record ContactsAdaptor(
        Long mobile,
        String email
) {
}
