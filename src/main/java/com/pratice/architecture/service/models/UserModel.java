package com.pratice.architecture.service.models;

import lombok.Builder;

@Builder
public record UserModel(
        Long regNo,
        UserCreationModel userCreationModel
) {

}
