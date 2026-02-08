package com.proposal_service.adapter.out.persistence;


import com.proposal_service.adapter.out.persistence.entity.ProposalEntity;
import com.proposal_service.adapter.out.persistence.mapper.ProposalMapper;
import com.proposal_service.adapter.out.persistence.repository.ProposalJpaRepository;
import com.proposal_service.adapter.out.persistence.repository.ProposalRepositoryPort;
import com.proposal_service.domain.ProposalDomain;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class ProposalRepositoryAdapter implements ProposalRepositoryPort {

    private final ProposalJpaRepository jpaRepository;
    private final ProposalMapper mapper;

    public ProposalRepositoryAdapter(
            ProposalJpaRepository jpaRepository,
            ProposalMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public ProposalDomain save(ProposalDomain proposal) {
        ProposalEntity entity = mapper.toEntity(proposal);
        jpaRepository.save(entity);
        return proposal;
    }

    @Override
    public Optional<ProposalDomain> findById(UUID proposalId) {
        return jpaRepository.findById(proposalId)
                .map(mapper::toDomain);
    }
}
