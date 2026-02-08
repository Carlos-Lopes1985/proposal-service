package com.proposal_service.domain;


import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ProposalDomain {

    private final UUID id;
    private final ProposalChannelDomain channel;
    private final ProposalTypeDomain type;
    private final BigDecimal amount;

    private ProposalStatusDomain status;
    private final OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    private final List<AsyncEventDomain> asyncEvents = new ArrayList<>();

    public static ProposalDomain restore(
            UUID id,
            ProposalChannelDomain channel,
            ProposalTypeDomain type,
            BigDecimal amount,
            ProposalStatusDomain status,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt
    ) {
        ProposalDomain proposal = new ProposalDomain(
                id,
                channel,
                type,
                amount,
                status,
                createdAt
        );

        proposal.updatedAt = updatedAt;
        return proposal;
    }


    public ProposalDomain(
            UUID id,
            ProposalChannelDomain channel,
            ProposalTypeDomain type,
            BigDecimal amount,
            ProposalStatusDomain status,
            OffsetDateTime createdAt
    ) {
        this.id = id;
        this.channel = channel;
        this.type = type;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = createdAt;
    }

    // 🔥 Factory
    public static ProposalDomain create(
            ProposalChannelDomain channel,
            ProposalTypeDomain type,
            BigDecimal amount
    ) {
        ProposalDomain proposal = new ProposalDomain(
                UUID.randomUUID(),
                channel,
                type,
                amount,
                ProposalStatusDomain.CREATED,
                OffsetDateTime.now()
        );

        proposal.addEvent("PROPOSAL_CREATED");
        return proposal;
    }

    // ===== Regras de domínio =====

    public void markUnderAnalysis() {
        this.status = ProposalStatusDomain.UNDER_ANALYSIS;
        addEvent("CREDIT_ANALYSIS_STARTED");
        touch();
    }

    public void approve() {
        this.status = ProposalStatusDomain.APPROVED;
        addEvent("PROPOSAL_APPROVED");
        touch();
    }

    public void reject() {
        this.status = ProposalStatusDomain.REJECTED;
        addEvent("PROPOSAL_REJECTED");
        touch();
    }

    private void addEvent(String stepName) {
        this.asyncEvents.add(
                AsyncEventDomain.create(stepName)
        );
    }

    private void touch() {
        this.updatedAt = OffsetDateTime.now();
    }

    // ===== Getters =====

    public UUID getId() { return id; }

    public ProposalChannelDomain getChannel() {
        return channel;
    }

    public ProposalTypeDomain getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public ProposalStatusDomain getStatus() {
        return status;
    }

    public void setStatus(ProposalStatusDomain status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<AsyncEventDomain> getAsyncEvents() {
        return asyncEvents;
    }
}
