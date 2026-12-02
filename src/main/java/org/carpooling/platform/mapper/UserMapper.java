package org.carpooling.platform.mapper;

import org.carpooling.platform.dto.request.RegisterRequestDTO;
import org.carpooling.platform.entity.User;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring",
        uses = StoppingPointMapper.class
)
public interface UserMapper {
    User toEntity(RegisterRequestDTO request);

    //UserResponseDTO toResponseDTO(Trip trip);
}
