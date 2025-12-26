package com.allemas.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "flight_events")
public class FlightEventEntity extends PanacheEntity {

    @Column(name = "event_id")
    public UUID eventId;

    @Column(name = "flight_id")
    public String flightId;

    @Column(name = "aircraft_id")
    public String aircraftId;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type")
    public FlightEventType eventType;

    @Column(name = "event_ts")
    public Instant eventTs;

    @Column(name = "payload")
    public String payload;
}
