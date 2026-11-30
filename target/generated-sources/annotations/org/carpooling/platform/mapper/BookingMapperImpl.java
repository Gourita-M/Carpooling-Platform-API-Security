package org.carpooling.platform.mapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.BookingRequestDTO;
import org.carpooling.platform.dto.response.BookingResponseDTO;
import org.carpooling.platform.entity.Booking;
import org.carpooling.platform.entity.Passenger;
import org.carpooling.platform.entity.StoppingPoint;
import org.carpooling.platform.entity.Trip;
import org.carpooling.platform.enums.BookingStatus;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-26T14:39:05+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.21.1 (Ubuntu)"
)
@Component
public class BookingMapperImpl implements BookingMapper {

    @Override
    public Booking toEntity(BookingRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        Booking booking = new Booking();

        booking.setNumberOfSeats( request.numberOfSeats() );

        return booking;
    }

    @Override
    public BookingResponseDTO toResponseDTO(Booking booking) {
        if ( booking == null ) {
            return null;
        }

        Long passengerId = null;
        Long tripId = null;
        Long pickUpPointId = null;
        Long dropOffPointId = null;
        Long id = null;
        int numberOfSeats = 0;
        BigDecimal totalAmount = null;
        LocalDateTime bookingDate = null;
        BookingStatus status = null;

        passengerId = bookingPassengerId( booking );
        tripId = bookingTripId( booking );
        pickUpPointId = bookingPickUpPointId( booking );
        dropOffPointId = bookingDropOffPointId( booking );
        id = booking.getId();
        numberOfSeats = booking.getNumberOfSeats();
        totalAmount = booking.getTotalAmount();
        bookingDate = booking.getBookingDate();
        status = booking.getStatus();

        BookingResponseDTO bookingResponseDTO = new BookingResponseDTO( id, passengerId, tripId, pickUpPointId, dropOffPointId, numberOfSeats, totalAmount, bookingDate, status );

        return bookingResponseDTO;
    }

    private Long bookingPassengerId(Booking booking) {
        Passenger passenger = booking.getPassenger();
        if ( passenger == null ) {
            return null;
        }
        return passenger.getId();
    }

    private Long bookingTripId(Booking booking) {
        Trip trip = booking.getTrip();
        if ( trip == null ) {
            return null;
        }
        return trip.getId();
    }

    private Long bookingPickUpPointId(Booking booking) {
        StoppingPoint pickUpPoint = booking.getPickUpPoint();
        if ( pickUpPoint == null ) {
            return null;
        }
        return pickUpPoint.getId();
    }

    private Long bookingDropOffPointId(Booking booking) {
        StoppingPoint dropOffPoint = booking.getDropOffPoint();
        if ( dropOffPoint == null ) {
            return null;
        }
        return dropOffPoint.getId();
    }
}
