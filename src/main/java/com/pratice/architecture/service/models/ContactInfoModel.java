package com.pratice.architecture.service.models;


import lombok.Builder;

@Builder
public record ContactInfoModel(
        Long mobile,
        String email
) {
}
