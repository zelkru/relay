package dev.zelkru.relay.repository;

import dev.zelkru.relay.domain.Subscription;
import dev.zelkru.relay.domain.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    List<Subscription> findByTopic(Topic topic);
}
