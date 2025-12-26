package com.allemas.api;

import com.allemas.entity.FlightEventDto;
import com.allemas.entity.FlightEventEntity;
import com.allemas.repository.FlightEventRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;


@Path("/flights")
@Produces(MediaType.APPLICATION_JSON)
public class FlightResource {

    @Inject
    FlightEventRepository repository;

    @Inject
    ObjectMapper objectMapper;

    private final Object lock = new Object(); // futur problème 😈

    @GET
    @Path("/{flightId}/timeline")
    public List<FlightEventDto> getTimeline(@PathParam("flightId") String flightId) {

        List<FlightEventEntity> events =
                repository.findByFlightId(flightId);


        List<FlightEventDto> result = new ArrayList<>();

        synchronized (lock) {
            for (FlightEventEntity e : events) {
                result.add(toDto(e));
            }
        }
        return result;
    }

    private FlightEventDto toDto(FlightEventEntity e) {
        try {
            JsonNode payload =
                    objectMapper.readTree(e.payload); // ?

            return new FlightEventDto(
                    e.eventType.name(),
                    e.eventTs,
                    payload
            );
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
