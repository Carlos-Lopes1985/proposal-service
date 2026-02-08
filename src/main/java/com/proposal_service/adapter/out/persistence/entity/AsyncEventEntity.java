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

    @Column(nullable = false)
    private String stepName;

    @Column(nullable = false)
    private OffsetDateTime occurredAt;

    public AsyncEventEntity() {
        // JPA
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public ProposalEntity getProposal() { return proposal; }
    public void setProposal(ProposalEntity proposal) { this.proposal = proposal; }

    public String getStepName() { return stepName; }
    public void setStepName(String stepName) { this.stepName = stepName; }

    public OffsetDateTime getOccurredAt() { return occurredAt; }
    public void setOccurredAt(OffsetDateTime occurredAt) { this.occurredAt = occurredAt; }
}
