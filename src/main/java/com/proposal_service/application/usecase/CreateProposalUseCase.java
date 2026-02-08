package com.proposal_service.application.usecase;

import com.proposal_service.domain.ProposalChannelDomain;
import com.proposal_service.domain.ProposalDomain;
import com.proposal_service.domain.ProposalTypeDomain;

import java.math.BigDecimal;

public interface CreateProposalUseCase {

    ProposalDomain execute(
            ProposalChannelDomain channel,
            ProposalTypeDomain type,
            BigDecimal amount
    );
}


