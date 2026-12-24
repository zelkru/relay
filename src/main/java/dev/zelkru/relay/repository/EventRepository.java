package dev.zelkru.relay.repository;

import dev.zelkru.relay.domain.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
