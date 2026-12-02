package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.PassengerRequestDTO;
import org.carpooling.platform.dto.response.PassengerResponseDTO;
import org.carpooling.platform.entity.Passenger;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T11:57:45+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.200.v20261008-1115, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
@Component
public class PassengerMapperImpl implements PassengerMapper {

    @Override
    public Passenger toEntity(PassengerRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Passenger passenger = new Passenger();

        return passenger;
    }

    @Override
    public PassengerResponseDTO toResponseDTO(Passenger passenger) {
        if ( passenger == null ) {
            return null;
        }

        Long id = null;

        id = passenger.getId();

        String lastName = null;
        String firstName = null;
        String email = null;
        String phone = null;

        PassengerResponseDTO passengerResponseDTO = new PassengerResponseDTO( id, lastName, firstName, email, phone );

        return passengerResponseDTO;
    }
}
