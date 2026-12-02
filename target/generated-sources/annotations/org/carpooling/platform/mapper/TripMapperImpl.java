package org.carpooling.platform.mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.StoppingPointRequestDTO;
import org.carpooling.platform.dto.request.TripRequestDTO;
import org.carpooling.platform.dto.response.TripResponseDTO;
import org.carpooling.platform.entity.Driver;
import org.carpooling.platform.entity.StoppingPoint;
import org.carpooling.platform.entity.Trip;
import org.carpooling.platform.entity.Vehicle;
import org.carpooling.platform.enums.TripStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T11:57:45+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.200.v20261008-1115, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
@Component
public class TripMapperImpl implements TripMapper {

    @Autowired
    private StoppingPointMapper stoppingPointMapper;

    @Override
    public Trip toEntity(TripRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Trip trip = new Trip();

        trip.setSeatsOffered( request.seatsOffered() );
        trip.setStoppingPoints( stoppingPointRequestDTOListToStoppingPointList( request.stoppingPoints() ) );

        return trip;
    }

    @Override
    public TripResponseDTO toResponseDTO(Trip trip) {
        if ( trip == null ) {
            return null;
        }

        Long driverId = null;
        Long vehicleId = null;
        int remainingSeats = 0;
        Long id = null;
        String departureCity = null;
        String destinationCity = null;
        LocalDateTime departureDate = null;
        int seatsOffered = 0;
        TripStatus status = null;

        driverId = tripDriverId( trip );
        vehicleId = tripVehicleId( trip );
        remainingSeats = trip.getRemainingSeats();
        id = trip.getId();
        departureCity = trip.getDepartureCity();
        destinationCity = trip.getDestinationCity();
        departureDate = trip.getDepartureDate();
        seatsOffered = trip.getSeatsOffered();
        status = trip.getStatus();

        TripResponseDTO tripResponseDTO = new TripResponseDTO( id, departureCity, destinationCity, departureDate, seatsOffered, remainingSeats, status, driverId, vehicleId );

        return tripResponseDTO;
    }

    protected List<StoppingPoint> stoppingPointRequestDTOListToStoppingPointList(List<StoppingPointRequestDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<StoppingPoint> list1 = new ArrayList<StoppingPoint>( list.size() );
        for ( StoppingPointRequestDTO stoppingPointRequestDTO : list ) {
            list1.add( stoppingPointMapper.toEntity( stoppingPointRequestDTO ) );
        }

        return list1;
    }

    private Long tripDriverId(Trip trip) {
        Driver driver = trip.getDriver();
        if ( driver == null ) {
            return null;
        }
        return driver.getId();
    }

    private Long tripVehicleId(Trip trip) {
        Vehicle vehicle = trip.getVehicle();
        if ( vehicle == null ) {
            return null;
        }
        return vehicle.getId();
    }
}
