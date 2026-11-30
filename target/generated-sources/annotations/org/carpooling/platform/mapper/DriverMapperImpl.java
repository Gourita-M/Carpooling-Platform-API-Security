package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.DriverRequestDTO;
import org.carpooling.platform.dto.response.DriverResponseDTO;
import org.carpooling.platform.entity.Driver;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-26T14:39:05+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.21.1 (Ubuntu)"
)
@Component
public class DriverMapperImpl implements DriverMapper {

    @Override
    public Driver toEntity(DriverRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Driver driver = new Driver();

        driver.setLastName( request.lastName() );
        driver.setFirstName( request.firstName() );
        driver.setEmail( request.email() );
        driver.setPhone( request.phone() );
        driver.setLicenseNumber( request.licenseNumber() );

        return driver;
    }

    @Override
    public DriverResponseDTO toResponseDTO(Driver driver) {
        if ( driver == null ) {
            return null;
        }

        Long id = null;
        String lastName = null;
        String firstName = null;
        String email = null;
        String phone = null;
        String licenseNumber = null;

        id = driver.getId();
        lastName = driver.getLastName();
        firstName = driver.getFirstName();
        email = driver.getEmail();
        phone = driver.getPhone();
        licenseNumber = driver.getLicenseNumber();

        DriverResponseDTO driverResponseDTO = new DriverResponseDTO( id, lastName, firstName, email, phone, licenseNumber );

        return driverResponseDTO;
    }
}
