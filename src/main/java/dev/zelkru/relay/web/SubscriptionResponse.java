package dev.zelkru.relay.web;

import dev.zelkru.relay.domain.Subscription;

import java.time.Instant;

public record SubscriptionResponse(Long id, Long topicId, Long endpointId, Instant createdAt) {
    public static SubscriptionResponse from(Subscription subscription) {
        return new SubscriptionResponse(
                subscription.getId(),
                subscription.getTopic().getId(),
                subscription.getEndpoint().getId(),
                subscription.getCreatedAt()
        );
    }
}
