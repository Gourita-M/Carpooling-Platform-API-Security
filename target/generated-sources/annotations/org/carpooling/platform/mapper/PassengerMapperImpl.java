package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.PassengerRequestDTO;
import org.carpooling.platform.dto.response.PassengerResponseDTO;
import org.carpooling.platform.entity.Passenger;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-26T14:39:05+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.21.1 (Ubuntu)"
)
@Component
public class PassengerMapperImpl implements PassengerMapper {

    @Override
    public Passenger toEntity(PassengerRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Passenger passenger = new Passenger();

        passenger.setLastName( request.lastName() );
        passenger.setFirstName( request.firstName() );
        passenger.setEmail( request.email() );
        passenger.setPhone( request.phone() );

        return passenger;
    }

    @Override
    public PassengerResponseDTO toResponseDTO(Passenger passenger) {
        if ( passenger == null ) {
            return null;
        }

        Long id = null;
        String lastName = null;
        String firstName = null;
        String email = null;
        String phone = null;

        id = passenger.getId();
        lastName = passenger.getLastName();
        firstName = passenger.getFirstName();
        email = passenger.getEmail();
        phone = passenger.getPhone();

        PassengerResponseDTO passengerResponseDTO = new PassengerResponseDTO( id, lastName, firstName, email, phone );

        return passengerResponseDTO;
    }
}
