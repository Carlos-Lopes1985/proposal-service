package com.proposal_service.adapter.in.web.controller.dto;

import com.proposal_service.domain.ProposalDomain;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public class CreateProposalResponse {

    private UUID id;
    private String status;
    private String canal;
    private String tipo;
    private BigDecimal valor;
    private OffsetDateTime criadoEm;

    public static CreateProposalResponse from(ProposalDomain domain) {
        CreateProposalResponse response = new CreateProposalResponse();
        response.id = domain.getId();
        response.status = domain.getStatus().name();
        response.canal = domain.getChannel().name();
        response.tipo = domain.getType().name();
        response.valor = domain.getAmount();
        response.criadoEm = domain.getCreatedAt();
        return response;
    }

    public UUID getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getCanal() {
        return canal;
    }

    public String getTipo() {
        return tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public OffsetDateTime getCriadoEm() {
        return criadoEm;
    }
}
