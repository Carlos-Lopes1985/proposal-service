package com.proposal_service.adapter.out.persistence.mapper;

import com.proposal_service.adapter.out.persistence.entity.*;
import com.proposal_service.domain.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProposalMapper {

    /* =========================
       Domain -> Entity
       ========================= */
    public ProposalEntity toEntity(ProposalDomain domain) {

        ProposalEntity entity = new ProposalEntity();
        entity.setId(domain.getId());
        entity.setChannel(mapChannel(domain.getChannel()));
        entity.setType(mapType(domain.getType()));
        entity.setAmount(domain.getAmount());
        entity.setStatus(mapStatus(domain.getStatus()));
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());

        List<AsyncEventEntity> eventEntities = new ArrayList<>();

        for (AsyncEventDomain event : domain.getAsyncEvents()) {
            AsyncEventEntity eventEntity = new AsyncEventEntity();
            eventEntity.setId(event.getId());
            eventEntity.setStage(mapStage(event.getStage()));
            eventEntity.setStatus(mapStageStatus(event.getStatus()));
            eventEntity.setFinishedAt(event.getFinishedAt());
            eventEntity.setProposal(entity);
            eventEntity.setStartedAt(event.getStartedAt());

            eventEntities.add(eventEntity);
        }

        entity.setAsyncEvents(eventEntities);

        return entity;
    }

    /* =========================
       Entity -> Domain
       ========================= */
    public ProposalDomain toDomain(ProposalEntity entity) {

        ProposalDomain domain = ProposalDomain.restore(
                entity.getId(),
                mapChannel(entity.getChannel()),
                mapType(entity.getType()),
                entity.getAmount(),
                mapStatus(entity.getStatus()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );

        for (AsyncEventEntity event : entity.getAsyncEvents()) {
            domain.getAsyncEvents().add(
                    AsyncEventDomain.restore(
                            event.getId(),
                            mapStage(event.getStage()),
                            mapStageStatus(event.getStatus()),
                            event.getStartedAt(),
                            event.getFinishedAt()
                    )
            );
        }

        return domain;
    }

    /* =========================
       Enum mappers
       ========================= */

    private ProposalChannelEntity mapChannel(ProposalChannelDomain domain) {
        return ProposalChannelEntity.valueOf(domain.name());
    }

    private ProposalChannelDomain mapChannel(ProposalChannelEntity entity) {
        return ProposalChannelDomain.valueOf(entity.name());
    }

    private ProposalTypeEntity mapType(ProposalTypeDomain domain) {
        return ProposalTypeEntity.valueOf(domain.name());
    }

    private ProposalTypeDomain mapType(ProposalTypeEntity entity) {
        return ProposalTypeDomain.valueOf(entity.name());
    }

    private ProposalStatusEntity mapStatus(ProposalStatusDomain domain) {
        return ProposalStatusEntity.valueOf(domain.name());
    }

    private ProposalStatusDomain mapStatus(ProposalStatusEntity entity) {
        return ProposalStatusDomain.valueOf(entity.name());
    }

    private ProposalStageEntity mapStage(ProposalStageDomain domain) {
        return ProposalStageEntity.valueOf(domain.name());
    }

    private ProposalStageDomain mapStage(ProposalStageEntity entity) {
        return ProposalStageDomain.valueOf(entity.name());
    }

    private ProposalStageStatusEntity mapStageStatus(ProposalStageStatusDomain domain) {
        return ProposalStageStatusEntity.valueOf(domain.name());
    }

    private ProposalStageStatusDomain mapStageStatus(ProposalStageStatusEntity entity) {
        return ProposalStageStatusDomain.valueOf(entity.name());
    }
}
