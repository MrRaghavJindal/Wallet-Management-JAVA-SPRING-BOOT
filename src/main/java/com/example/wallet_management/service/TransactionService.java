package com.example.wallet_management.service;

import com.example.wallet_management.dto.transaction.TransactionRequestDto;
import com.example.wallet_management.dto.transaction.TransactionResponseDto;
import com.example.wallet_management.exception.ApiException;
import com.example.wallet_management.mapper.TransactionMapper;
import com.example.wallet_management.model.Transaction;
import com.example.wallet_management.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.wallet_management.reposervice.TransactionRepoService;
import com.example.wallet_management.reposervice.UserRepoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class TransactionService {

    private final UserRepoService userRepoService;
    private final TransactionRepoService transactionRepoService;
    private static final Logger log = LogManager.getLogger(TransactionService.class);

    public TransactionService(UserRepoService userRepoService,
                              TransactionRepoService transactionRepoService) {
        this.userRepoService = userRepoService;
        this.transactionRepoService = transactionRepoService;
    }

    @Transactional
    public TransactionResponseDto createTransaction(TransactionRequestDto requestDTO) {
        log.info("Starting transaction: SenderId={}, ReceiverId={}, Amount={}", 
                 requestDTO.getSenderId(), requestDTO.getReceiverId(), requestDTO.getAmount());

        Long senderId = requestDTO.getSenderId();
        Long receiverId = requestDTO.getReceiverId();

        Long firstId = senderId < receiverId ? senderId : receiverId;
        Long secondId = senderId < receiverId ? receiverId : senderId;

        User firstUser = userRepoService.findUserById(firstId)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", firstId);
                    return new ApiException("User not found with id: " + firstId);
                });

        User secondUser = userRepoService.findUserById(secondId)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", secondId);
                    return new ApiException("User not found with id: " + secondId);
                });

        User sender = firstUser.getId().equals(senderId) ? firstUser : secondUser;
        User receiver = firstUser.getId().equals(receiverId) ? firstUser : secondUser;

        log.debug("Resolved Sender: {} (Balance={}), Receiver: {} (Balance={})", 
                  sender.getId(), sender.getBalance(), receiver.getId(), receiver.getBalance());

        if (sender.getBalance() < requestDTO.getAmount()) {
            log.warn("Insufficient balance: SenderId={}, Balance={}, AttemptedAmount={}", 
                     senderId, sender.getBalance(), requestDTO.getAmount());
            throw new ApiException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance() - requestDTO.getAmount());
        receiver.setBalance(receiver.getBalance() + requestDTO.getAmount());
        userRepoService.save(sender);
        userRepoService.save(receiver);

        log.info("Updated balances: SenderId={}, NewBalance={}, ReceiverId={}, NewBalance={}", 
                 senderId, sender.getBalance(), receiverId, receiver.getBalance());

        Transaction transaction = TransactionMapper.toEntity(requestDTO, sender, receiver);
        Transaction savedTransaction = transactionRepoService.save(transaction);

        log.info("Transaction completed successfully. TransactionId={}, Amount={}", 
                 savedTransaction.getId(), savedTransaction.getAmount());

        return TransactionMapper.toResponseDTO(savedTransaction);
    }

    public List<TransactionResponseDto> getAllTransactions() {
        log.info("Fetching all transactions");
        List<TransactionResponseDto> transactions = transactionRepoService.findAll()
                .stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());
        log.debug("Total transactions fetched: {}", transactions.size());
        return transactions;
    }

    public List<TransactionResponseDto> getTransactionById(Long id) {
        log.info("Fetching transaction by ID: {}", id);
        List<TransactionResponseDto> transactions = transactionRepoService.findById(id)
                .stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());

        if (transactions.isEmpty()) {
            log.warn("No transaction found with ID: {}", id);
        } else {
            log.debug("Transaction found for ID: {}", id);
        }
        return transactions;
    }

    public List<TransactionResponseDto> filterTransactions(
            Long senderId,
            Long receiverId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            Integer month,
            Integer year
    ) {
        log.info("Filtering transactions: senderId={}, receiverId={}, start={}, end={}, month={}, year={}",
                 senderId, receiverId, startDate, endDate, month, year);

        User firstUser = userRepoService.findById(senderId)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", senderId);
                    return new ApiException("User not found with id: " + senderId);
                });

        User secondUser = userRepoService.findById(receiverId)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", receiverId);
                    return new ApiException("User not found with id: " + receiverId);
                });

        List<Transaction> transactions = transactionRepoService.filterTransactions(
                senderId, receiverId, startDate, endDate, month, year);

        log.debug("Transactions fetched: {}", transactions.size());

        return transactions.stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
} 