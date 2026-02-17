package com.pratice.architecture.service.models;


import lombok.Builder;

@Builder
public record UserCreationModel(
        PersonalInfoModel personalInfoModel,
        ContactInfoModel contactInfoModel
) {
}
