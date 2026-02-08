package com.proposal_service.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "proposal_async_event")
public class AsyncEventEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proposal_id", nullable = false)
    private ProposalEntity proposal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalStageEntity stage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalStageStatusEntity status;

    @Column(nullable = false)
    private OffsetDateTime startedAt;

    @Column
    private OffsetDateTime finishedAt;

    public AsyncEventEntity() {
        // JPA
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public ProposalEntity getProposal() { return proposal; }
    public void setProposal(ProposalEntity proposal) { this.proposal = proposal; }

    public ProposalStageEntity getStage() {
        return stage;
    }

    public void setStage(ProposalStageEntity stage) {
        this.stage = stage;
    }

    public ProposalStageStatusEntity getStatus() {
        return status;
    }

    public void setStatus(ProposalStageStatusEntity status) {
        this.status = status;
    }

    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(OffsetDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public OffsetDateTime getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(OffsetDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }
}
