package org.carpooling.platform.mapper;

import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.VehicleRequestDTO;
import org.carpooling.platform.dto.response.VehicleResponseDTO;
import org.carpooling.platform.entity.Driver;
import org.carpooling.platform.entity.Vehicle;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-26T14:39:04+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.21.1 (Ubuntu)"
)
@Component
public class VehicleMapperImpl implements VehicleMapper {

    @Override
    public Vehicle toEntity(VehicleRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Vehicle vehicle = new Vehicle();

        vehicle.setMake( request.make() );
        vehicle.setModel( request.model() );
        vehicle.setRegistrationNumber( request.registrationNumber() );
        vehicle.setColor( request.color() );
        vehicle.setCapacity( request.capacity() );

        return vehicle;
    }

    @Override
    public VehicleResponseDTO toResponseDTO(Vehicle vehicle) {
        if ( vehicle == null ) {
            return null;
        }

        Long driverId = null;
        Long id = null;
        String make = null;
        String model = null;
        String registrationNumber = null;
        String color = null;
        int capacity = 0;

        driverId = vehicleDriverId( vehicle );
        id = vehicle.getId();
        make = vehicle.getMake();
        model = vehicle.getModel();
        registrationNumber = vehicle.getRegistrationNumber();
        color = vehicle.getColor();
        capacity = vehicle.getCapacity();

        VehicleResponseDTO vehicleResponseDTO = new VehicleResponseDTO( id, make, model, registrationNumber, color, capacity, driverId );

        return vehicleResponseDTO;
    }

    private Long vehicleDriverId(Vehicle vehicle) {
        Driver driver = vehicle.getDriver();
        if ( driver == null ) {
            return null;
        }
        return driver.getId();
    }
}
