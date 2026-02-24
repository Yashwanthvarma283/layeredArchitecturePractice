package com.pratice.architecture.controller.dto;

public record UserCreationDTO(
        PersonalInfoDTO personalInfoDTO,
        ContactInfoDTO contactInfoDTO
) {
}
