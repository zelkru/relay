package dev.zelkru.relay.repository;

import dev.zelkru.relay.domain.Organization;
import dev.zelkru.relay.domain.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    Optional<Topic> findByIdAndOrganization(Long id, Organization organization);

    List<Topic> findByOrganization(Organization organization);
}
