package com.allemas.services;


import com.allemas.entity.FlightEventEntity;
import com.allemas.entity.FlightEventType;
import com.allemas.repository.FlightEventRepository;
import io.quarkus.runtime.Startup;
import io.quarkus.runtime.StartupEvent;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.Instant;
import java.util.Random;
import java.util.UUID;

@Startup
@ApplicationScoped
public class FlightEventGenerator {

    @Inject
    FlightEventRepository repository;

    private static final int NUM_EVENTS = 500_000;
    private static final String[] FLIGHT_IDS = {"AF1234", "BA4321", "LH9876", "KL5555"};

    private final Random random = new Random();

    void onStart(@Observes StartupEvent ev) {
        generateEvents();
    }


@Transactional
    public void generateEvents() {
        System.out.println("🚀 FlightEventGenerator started");
        for (int i = 0; i < NUM_EVENTS; i++) {
            FlightEventEntity e = new FlightEventEntity();
            e.flightId = FLIGHT_IDS[random.nextInt(FLIGHT_IDS.length)];
            e.eventTs = Instant.now().minusMillis(random.nextInt(1_000_000)); // ✅ Instant
            e.eventType = FlightEventType.values()[random.nextInt(FlightEventType.values().length)];
            e.payload = "{\"dummy\":\"" + UUID.randomUUID() + "\"}";

            repository.persist(e);

            // flush batch tous les 500 inserts pour ne pas saturer la mémoire
            if (i % 5000 == 0) {
                repository.flush();
            }
        }
        System.out.println("✅ 50k flight events generated");
    }
}