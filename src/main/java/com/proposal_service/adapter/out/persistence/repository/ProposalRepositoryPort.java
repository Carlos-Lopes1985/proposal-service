package com.proposal_service.adapter.out.persistence.repository;

import com.proposal_service.domain.ProposalDomain;

import java.util.Optional;
import java.util.UUID;

public interface ProposalRepositoryPort {

    ProposalDomain save(ProposalDomain proposal);

    Optional<ProposalDomain> findById(UUID proposalId);
}
