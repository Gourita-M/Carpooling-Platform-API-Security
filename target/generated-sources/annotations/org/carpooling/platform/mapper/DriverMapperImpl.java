package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.DriverRequestDTO;
import org.carpooling.platform.dto.response.DriverResponseDTO;
import org.carpooling.platform.entity.Driver;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T11:57:45+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.200.v20261008-1115, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
@Component
public class DriverMapperImpl implements DriverMapper {

    @Override
    public Driver toEntity(DriverRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Driver driver = new Driver();

        driver.setLicenseNumber( request.licenseNumber() );

        return driver;
    }

    @Override
    public DriverResponseDTO toResponseDTO(Driver driver) {
        if ( driver == null ) {
            return null;
        }

        Long id = null;
        String licenseNumber = null;

        id = driver.getId();
        licenseNumber = driver.getLicenseNumber();

        String lastName = null;
        String firstName = null;
        String email = null;
        String phone = null;

        DriverResponseDTO driverResponseDTO = new DriverResponseDTO( id, lastName, firstName, email, phone, licenseNumber );

        return driverResponseDTO;
    }
}
