package com.proposal_service.domain;

import java.time.OffsetDateTime;
import java.util.UUID;

public class AsyncEventDomain {

    private final UUID id;
    private final String stepName;
    private final OffsetDateTime occurredAt;

    private AsyncEventDomain(UUID id, String stepName, OffsetDateTime occurredAt) {
        this.id = id;
        this.stepName = stepName;
        this.occurredAt = occurredAt;
    }

    /* ========= FACTORY (novo evento) ========= */
    public static AsyncEventDomain create(String stepName) {
        return new AsyncEventDomain(
                UUID.randomUUID(),
                stepName,
                OffsetDateTime.now()
        );
    }

    /* ========= RESTORE (evento do banco) ========= */
    public static AsyncEventDomain restore(
            UUID id,
            String stepName,
            OffsetDateTime occurredAt
    ) {
        return new AsyncEventDomain(id, stepName, occurredAt);
    }

    /* ========= Getters ========= */

    public UUID getId() {
        return id;
    }

    public String getStepName() {
        return stepName;
    }

    public OffsetDateTime getOccurredAt() {
        return occurredAt;
    }
}
