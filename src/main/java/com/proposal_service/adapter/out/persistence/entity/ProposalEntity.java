package com.proposal_service.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "proposal")
public class ProposalEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalChannelEntity channel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalTypeEntity type;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProposalStatusEntity status;

    @Column(nullable = false)
    private OffsetDateTime createdAt;

    @Column
    private OffsetDateTime updatedAt;

    @OneToMany(
            mappedBy = "proposal",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
    private List<AsyncEventEntity> asyncEvents;

    public ProposalEntity() {
        // JPA
    }

    // getters e setters simples (JPA)
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public ProposalChannelEntity getChannel() {
        return channel;
    }

    public void setChannel(ProposalChannelEntity channel) {
        this.channel = channel;
    }

    public ProposalTypeEntity getType() {
        return type;
    }

    public void setType(ProposalTypeEntity type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public ProposalStatusEntity getStatus() {
        return status;
    }

    public void setStatus(ProposalStatusEntity status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<AsyncEventEntity> getAsyncEvents() { return asyncEvents; }
    public void setAsyncEvents(List<AsyncEventEntity> asyncEvents) { this.asyncEvents = asyncEvents; }
}
