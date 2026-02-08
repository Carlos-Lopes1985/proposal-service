package com.proposal_service.domain;

import java.time.OffsetDateTime;
import java.util.UUID;
public class AsyncEventDomain {

    private final UUID id;
    private final ProposalStageDomain stage;
    private ProposalStageStatusDomain status;
    private final OffsetDateTime startedAt;
    private OffsetDateTime finishedAt;

    private AsyncEventDomain(
            UUID id,
            ProposalStageDomain stage,
            ProposalStageStatusDomain status,
            OffsetDateTime startedAt,
            OffsetDateTime finishedAt
    ) {
        this.id = id;
        this.stage = stage;
        this.status = status;
        this.startedAt = startedAt;
        this.finishedAt = finishedAt;
    }

    /* ===== Factory ===== */
    public static AsyncEventDomain start(ProposalStageDomain stage) {
        return new AsyncEventDomain(
                UUID.randomUUID(),
                stage,
                ProposalStageStatusDomain.STARTED,
                OffsetDateTime.now(),
                OffsetDateTime.now()
        );
    }

    /* ===== Restore ===== */
    public static AsyncEventDomain restore(
            UUID id,
            ProposalStageDomain stage,
            ProposalStageStatusDomain status,
            OffsetDateTime startedAt,
            OffsetDateTime finishedAt
    ) {
        return new AsyncEventDomain(
                id,
                stage,
                status,
                startedAt,
                finishedAt
        );
    }

    /* ===== Regras ===== */
    public void complete(ProposalStageStatusDomain status) {
        this.status = ProposalStageStatusDomain.COMPLETED;
        this.finishedAt = OffsetDateTime.now();
    }

    public void fail() {
        this.status = ProposalStageStatusDomain.FAILED;
        this.finishedAt = OffsetDateTime.now();
    }

    /* ===== Getters ===== */
    public UUID getId() { return id; }
    public ProposalStageDomain getStage() { return stage; }
    public ProposalStageStatusDomain getStatus() { return status; }
    public OffsetDateTime getStartedAt() { return startedAt; }
    public OffsetDateTime getFinishedAt() { return finishedAt; }
}


