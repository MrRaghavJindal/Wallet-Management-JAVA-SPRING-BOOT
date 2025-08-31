package com.example.wallet_management.mapper;

import com.example.wallet_management.dto.transaction.TransactionRequestDto;
import com.example.wallet_management.dto.transaction.TransactionResponseDto;
import com.example.wallet_management.model.Transaction;
import com.example.wallet_management.model.User;

public class TransactionMapper {

    public static Transaction toEntity(TransactionRequestDto dto, User sender, User receiver) {
        Transaction transaction = new Transaction();
        transaction.setSender(sender);
        transaction.setReceiver(receiver);
        transaction.setAmount(dto.getAmount());
        return transaction;
    }

    public static TransactionResponseDto toResponseDTO(Transaction transaction) {
        TransactionResponseDto dto = new TransactionResponseDto();
        dto.setId(transaction.getId());
        dto.setSenderId(transaction.getSender().getId());
        dto.setReceiverId(transaction.getReceiver().getId());
        dto.setAmount(transaction.getAmount());
        dto.setTimestamp(transaction.getTimestamp());
        return dto;
    }
}
