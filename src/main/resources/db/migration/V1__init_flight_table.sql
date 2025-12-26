CREATE TABLE IF NOT EXISTS flight_event_entity (
                                                   id BIGSERIAL PRIMARY KEY,
                                                   flight_id VARCHAR(10) NOT NULL,
    event_ts TIMESTAMP NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    payload TEXT
    );