package tech.csm.service;

import tech.csm.entity.UserEntity;

public interface AuthService {

    UserEntity authenticate(String username, String rawPassword);
}
