package com.example.wallet_management.controller;

import com.example.wallet_management.dto.transaction.TransactionRequestDto;
import com.example.wallet_management.dto.transaction.TransactionResponseDto;
import com.example.wallet_management.dto.transactionFilter.TransactionFilterRequestDto;
import com.example.wallet_management.service.TransactionService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionResponseDto createTransaction(@Valid @RequestBody TransactionRequestDto requestDTO) {
        log.info("POST /transactions called with senderId={}, receiverId={}, amount={}",
                requestDTO.getSenderId(), requestDTO.getReceiverId(), requestDTO.getAmount());

        TransactionResponseDto response = transactionService.createTransaction(requestDTO);

        log.info("Transaction created successfully with id={}, senderId={}, receiverId={}, amount={}",
                response.getId(), response.getSenderId(), response.getReceiverId(), response.getAmount());

        return response;
    }

    @GetMapping
    public List<TransactionResponseDto> getAllTransactions() {
        log.info("GET /transactions called");
        List<TransactionResponseDto> transactions = transactionService.getAllTransactions();
        log.info("Returning {} transactions", transactions.size());
        return transactions;
    }

    @GetMapping("/{id}")
    public List<TransactionResponseDto> getTransactionById(@PathVariable Long id) {
        log.info("GET /transactions/{} called", id);
        List<TransactionResponseDto> responses = transactionService.getTransactionById(id);
        log.info("Returning {} transactions for id={}", responses.size(), id);
        return responses;
    }

    @PostMapping("/filter")
    public List<TransactionResponseDto> filterTransactions(@RequestBody TransactionFilterRequestDto filterRequest) {
        log.info("POST /transactions/filter called with senderId={}, receiverId={}, startDate={}, endDate={}, month={}, year={}",
                filterRequest.getSenderId(), filterRequest.getReceiverId(),
                filterRequest.getStartDate(), filterRequest.getEndDate(),
                filterRequest.getMonth(), filterRequest.getYear());

        List<TransactionResponseDto> responses = transactionService.filterTransactions(
                filterRequest.getSenderId(),
                filterRequest.getReceiverId(),
                filterRequest.getStartDate(),
                filterRequest.getEndDate(),
                filterRequest.getMonth(),
                filterRequest.getYear()
        );

        log.info("Filter returned {} transactions", responses.size());
        return responses;
    }
}
