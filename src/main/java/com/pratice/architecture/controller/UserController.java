package com.pratice.architecture.controller;

import com.pratice.architecture.controller.dto.UserCreationDTO;
import com.pratice.architecture.service.UserService;
import com.pratice.architecture.service.models.ContactInfoModel;
import com.pratice.architecture.service.models.PersonalInfoModel;
import com.pratice.architecture.service.models.UserCreationModel;
import com.pratice.architecture.service.models.UserModel;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/user/create")
    public String create(@RequestBody UserCreationDTO userCreationDTO){

        UserCreationModel userCreationModel=UserCreationModel.builder()
                .personalInfoModel(PersonalInfoModel.builder()
                        .firstName(userCreationDTO.personalInfoDTO().firstName())
                        .lastName(userCreationDTO.personalInfoDTO().lastName())
                        .dob(userCreationDTO.personalInfoDTO().dob())
                        .build())
                .contactInfoModel(ContactInfoModel.builder()
                        .email(userCreationDTO.contactInfoDTO().email())
                        .mobile(userCreationDTO.contactInfoDTO().mobile())
                        .build())
        .build();

        userService.create(userCreationModel);

        return "New User Created";

    }

}
