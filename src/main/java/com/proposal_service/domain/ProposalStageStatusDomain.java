package com.proposal_service.domain;

public enum ProposalStageStatusDomain {
    COMPLETED,
    STARTED,    // Etapa iniciada
    APPROVED,   // Etapa concluída com sucesso
    REJECTED,   // Etapa recusada (regra de negócio)
    FAILED      // Erro técnico (timeout, exceção, etc)
}

