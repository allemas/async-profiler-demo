package com.allemas.repository;

import com.allemas.entity.FlightEventEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class FlightEventRepository
        implements PanacheRepository<FlightEventEntity> {

    public List<FlightEventEntity> findByFlightId(String flightId) {
        return find("flightId", flightId).list();
    }
}
