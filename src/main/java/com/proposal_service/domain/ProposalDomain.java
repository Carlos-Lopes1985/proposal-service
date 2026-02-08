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

    // =====================
    // FACTORIES
    // =====================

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

        // primeira etapa da saga
        proposal.startStage(ProposalStageDomain.PROPOSAL);

        return proposal;
    }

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

    // =====================
    // CONSTRUTOR
    // =====================

    private ProposalDomain(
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

    // =====================
    // REGRAS DE NEGÓCIO
    // =====================

    public void markUnderAnalysis() {
        this.status = ProposalStatusDomain.UNDER_ANALYSIS;
        startStage(ProposalStageDomain.CREDIT_ANALYSIS);
        touch();
    }

    public void approve() {
        this.status = ProposalStatusDomain.APPROVED;
        finishStage(ProposalStageDomain.FINAL_DECISION, ProposalStageStatusDomain.APPROVED);
        touch();
    }

    public void reject() {
        this.status = ProposalStatusDomain.REJECTED;
        finishStage(ProposalStageDomain.FINAL_DECISION, ProposalStageStatusDomain.REJECTED);
        touch();
    }

    // =====================
    // CONTROLE DE ETAPAS (SAGA)
    // =====================

    public void startStage(ProposalStageDomain stage) {
        this.asyncEvents.add(
                AsyncEventDomain.start(stage)
        );
    }

    public void finishStage(
            ProposalStageDomain stage,
            ProposalStageStatusDomain status
    ) {
        asyncEvents.stream()
                .filter(e -> e.getStage() == stage && e.getStatus() == ProposalStageStatusDomain.STARTED)
                .findFirst()
                .ifPresent(event -> {
                    if (status == ProposalStageStatusDomain.FAILED) {
                        event.fail();
                    } else {
                        event.complete(status);
                    }
                });
    }


    private void touch() {
        this.updatedAt = OffsetDateTime.now();
    }

    // =====================
    // GETTERS
    // =====================

    public UUID getId() {
        return id;
    }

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

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<AsyncEventDomain> getAsyncEvents() {
        return asyncEvents;
    }
}
