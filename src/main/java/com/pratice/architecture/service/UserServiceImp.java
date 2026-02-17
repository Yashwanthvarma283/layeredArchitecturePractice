package com.pratice.architecture.service;


import com.pratice.architecture.service.adaptor.ContactsAdaptor;
import com.pratice.architecture.service.adaptor.PersonalAdaptor;
import com.pratice.architecture.service.adaptor.UserModelAdaptor;
import com.pratice.architecture.service.models.UserCreationModel;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService{

    @Override
    public void create(UserCreationModel userCreationModel) {

        UserModelAdaptor userModelAdaptor=UserModelAdaptor.builder()
                .contactsAdaptor(ContactsAdaptor.builder()
                        .email(userCreationModel.contactInfoModel().email())
                        .mobile(userCreationModel.contactInfoModel().mobile())
                        .build())
                .personalAdaptor(PersonalAdaptor.builder()
                        .firstName(userCreationModel.personalInfoModel().firstName())
                        .lastName(userCreationModel.personalInfoModel().lastName())
                        .dob(userCreationModel.personalInfoModel().dob())
                        .build())
                .build();


    }
}
