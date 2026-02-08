package com.proposal_service.adapter.out.persistence.repository;



import com.proposal_service.adapter.out.persistence.entity.ProposalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProposalJpaRepository
        extends JpaRepository<ProposalEntity, UUID> {
}
