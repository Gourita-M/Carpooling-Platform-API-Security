package org.carpooling.platform.mapper;

import org.carpooling.platform.dto.request.TripRequestDTO;
import org.carpooling.platform.dto.request.UserRequestDTO;
import org.carpooling.platform.dto.response.TripResponseDTO;
import org.carpooling.platform.entity.Trip;
import org.carpooling.platform.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        componentModel = "spring",
        uses = StoppingPointMapper.class
)
public interface UserMapper {
    User toEntity(UserRequestDTO request);

    //UserResponseDTO toResponseDTO(Trip trip);
}
