package com.proposal_service.application.service;

import com.proposal_service.adapter.out.persistence.repository.ProposalRepositoryPort;
import com.proposal_service.application.usecase.CreateProposalUseCase;
import com.proposal_service.domain.ProposalChannelDomain;
import com.proposal_service.domain.ProposalDomain;
import com.proposal_service.domain.ProposalTypeDomain;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CreateProposalService implements CreateProposalUseCase {

    private final ProposalRepositoryPort proposalRepository;

    public CreateProposalService(ProposalRepositoryPort proposalRepository) {
        this.proposalRepository = proposalRepository;
    }

    @Override
    public ProposalDomain execute(
            ProposalChannelDomain channel,
            ProposalTypeDomain type,
            BigDecimal amount
    ) {
        // 1️⃣ cria o domínio (regras dentro do domínio)
        ProposalDomain proposal = ProposalDomain.create(
                channel,
                type,
                amount
        );

        // 2️⃣ salva
        return proposalRepository.save(proposal);
    }
}

