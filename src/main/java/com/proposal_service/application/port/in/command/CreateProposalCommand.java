package com.proposal_service.application.port.in.command;

import com.proposal_service.domain.ProposalChannelDomain;
import com.proposal_service.domain.ProposalTypeDomain;

import java.math.BigDecimal;

public record CreateProposalCommand(
        ProposalChannelDomain channel,
        ProposalTypeDomain type,
        BigDecimal amount
) {
}
