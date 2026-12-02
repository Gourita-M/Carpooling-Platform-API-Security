package org.carpooling.platform.mapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.carpooling.platform.dto.request.StoppingPointRequestDTO;
import org.carpooling.platform.dto.response.StoppingPointResponseDTO;
import org.carpooling.platform.entity.StoppingPoint;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-02T11:57:45+0100",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.200.v20261008-1115, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
@Component
public class StoppingPointMapperImpl implements StoppingPointMapper {

    @Override
    public StoppingPoint toEntity(StoppingPointRequestDTO request) {
        if ( request == null ) {
            return null;
        }

        StoppingPoint stoppingPoint = new StoppingPoint();

        stoppingPoint.setCity( request.city() );
        stoppingPoint.setPointOrder( request.pointOrder() );
        stoppingPoint.setPassingTime( request.passingTime() );
        stoppingPoint.setPriceFromDeparture( request.priceFromDeparture() );

        return stoppingPoint;
    }

    @Override
    public StoppingPointResponseDTO toResponseDTO(StoppingPoint stoppingPoint) {
        if ( stoppingPoint == null ) {
            return null;
        }

        Long id = null;
        String city = null;
        int pointOrder = 0;
        LocalDateTime passingTime = null;
        BigDecimal priceFromDeparture = null;

        id = stoppingPoint.getId();
        city = stoppingPoint.getCity();
        pointOrder = stoppingPoint.getPointOrder();
        passingTime = stoppingPoint.getPassingTime();
        priceFromDeparture = stoppingPoint.getPriceFromDeparture();

        StoppingPointResponseDTO stoppingPointResponseDTO = new StoppingPointResponseDTO( id, city, pointOrder, passingTime, priceFromDeparture );

        return stoppingPointResponseDTO;
    }
}
