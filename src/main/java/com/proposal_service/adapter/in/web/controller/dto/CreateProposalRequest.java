package com.proposal_service.adapter.in.web.controller.dto;

import java.math.BigDecimal;

public class CreateProposalRequest {

    /**
     * Canal de origem da proposta
     * Ex: APP, WEB, LOJA
     */
    private String canal;

    /**
     * Tipo da proposta
     * Ex: PESSOAL, IMOBILIARIO, CONSIGNADO
     */
    private String tipo;

    /**
     * Valor solicitado
     */
    private BigDecimal valor;

    public CreateProposalRequest() {
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}
