package dev.zelkru.relay.web;

import jakarta.validation.constraints.NotNull;
import tools.jackson.databind.JsonNode;

public record IngestEventRequest(@NotNull JsonNode payload) {
}
