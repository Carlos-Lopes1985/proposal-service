package com.proposal_service.domain;

public enum ProposalStageDomain {

    PROPOSAL,          // Criação da proposta
    LOAN,              // Orquestração do empréstimo
    CREDIT_ANALYSIS,   // Análise de crédito
    LOAN_CALCULATION,  // Cálculo de taxas/parcelas
    FRAUD_CHECK,       // Antifraude
    FINAL_DECISION     // Decisão final
}
