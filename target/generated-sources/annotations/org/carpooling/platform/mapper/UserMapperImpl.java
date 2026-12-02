package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.UserRequestDTO;
import org.carpooling.platform.entity.User;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T11:57:45+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.200.v20261008-1115, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        User user = new User();

        user.setLastName( request.lastName() );
        user.setFirstName( request.firstName() );
        user.setPhone( request.phone() );
        user.setEmail( request.email() );
        user.setPassword( request.password() );
        user.setRole( request.role() );

        return user;
    }
}
