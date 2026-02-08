package com.proposal_service.adapter.in.web.controller;

import com.proposal_service.adapter.in.web.controller.dto.CreateProposalRequest;
import com.proposal_service.adapter.in.web.controller.dto.CreateProposalResponse;
import com.proposal_service.application.usecase.CreateProposalUseCase;
import com.proposal_service.domain.ProposalChannelDomain;
import com.proposal_service.domain.ProposalDomain;
import com.proposal_service.domain.ProposalTypeDomain;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/proposals")
public class ProposalController {

    private final CreateProposalUseCase createProposalUseCase;

    public ProposalController(CreateProposalUseCase createProposalUseCase) {
        this.createProposalUseCase = createProposalUseCase;
    }

    @PostMapping
    public ResponseEntity<CreateProposalResponse> create(
            @RequestBody CreateProposalRequest request
    ) {
        ProposalDomain proposal = createProposalUseCase.execute(
                ProposalChannelDomain.valueOf(request.getCanal()),
                ProposalTypeDomain.valueOf(request.getTipo()),
                request.getValor()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreateProposalResponse.from(proposal));
    }
}

