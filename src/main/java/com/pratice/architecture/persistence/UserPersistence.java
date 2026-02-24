package com.pratice.architecture.persistence;

import com.pratice.architecture.persistence.entity.User;
import com.pratice.architecture.service.adaptor.UserAdaptor;
import com.pratice.architecture.service.adaptor.UserModelAdaptor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
@AllArgsConstructor
public class UserPersistence implements UserAdaptor {

    private final UserRepository userRepository;

    @Override
    public void createUser(UserModelAdaptor userModelAdaptor) {
        User entity=new User();
        entity.setKeyId(UUID.randomUUID());
        entity.setEmail(userModelAdaptor.contactsAdaptor().email());
        entity.setPhoneNumber(userModelAdaptor.contactsAdaptor().mobile());
        entity.setFirstName(userModelAdaptor.personalAdaptor().firstName());
        entity.setLastName(userModelAdaptor.personalAdaptor().lastName());
        entity.setDob(userModelAdaptor.personalAdaptor().dob());
        entity.setDept(userModelAdaptor.personalAdaptor().dept());

        userRepository.save(entity);
    }
}
