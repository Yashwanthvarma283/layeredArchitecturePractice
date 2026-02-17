package com.pratice.architecture.service;

import com.pratice.architecture.service.models.UserCreationModel;
import com.pratice.architecture.service.models.UserModel;
import org.springframework.stereotype.Service;

public interface UserService {
    void create(UserCreationModel userCreationModel);
}
