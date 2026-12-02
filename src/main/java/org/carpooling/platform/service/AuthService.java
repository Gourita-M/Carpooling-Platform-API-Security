package org.carpooling.platform.service;

import org.carpooling.platform.dto.request.UserRequestDTO;
import org.carpooling.platform.entity.User;

public interface AuthService {
    boolean login(String email);
    UserRequestDTO register(UserRequestDTO user);
    void logout();
}
