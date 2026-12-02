package org.carpooling.platform.service.impl;

import lombok.RequiredArgsConstructor;
import org.carpooling.platform.dto.request.UserRequestDTO;
import org.carpooling.platform.entity.User;
import org.carpooling.platform.mapper.UserMapper;
import org.carpooling.platform.repository.DriverRepository;
import org.carpooling.platform.repository.PassengerRepository;
import org.carpooling.platform.repository.UserRepository;
import org.carpooling.platform.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final PasswordEncoder passwordEncoder;
    private final DriverRepository driverRepository;
    private final PassengerRepository passengerRepository;
    private final UserRepository userRepository;
    private final UserMapper mapper;

    public boolean login(String email){
        return false;
    }

    public UserRequestDTO register(UserRequestDTO request){
        System.out.println("waahwah");
        String encodedPassword = passwordEncoder.encode(request.password());
        User user = mapper.toEntity(request);
        return user;
    }
    public void logout(){

    }
}
