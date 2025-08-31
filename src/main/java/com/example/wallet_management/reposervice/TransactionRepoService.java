package com.example.wallet_management.reposervice;

import com.example.wallet_management.model.Transaction;
import com.example.wallet_management.repository.TransactionRepository;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionRepoService {

    private final TransactionRepository transactionRepository;

    public TransactionRepoService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction save(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }

    public List<Transaction> findById(Long id) {
        return transactionRepository.findAllByUserId(id);
    }

     public List<Transaction> filterTransactions(
            Long senderId,
            Long receiverId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            Integer month,
            Integer year
    ) {
        Specification<Transaction> spec = Specification.where(null);

        if (senderId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("sender").get("id"), senderId));
        }
        if (receiverId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("receiver").get("id"), receiverId));
        }
        if (startDate != null && endDate != null) {
            spec = spec.and((root, query, cb) ->
                    cb.between(root.get("timestamp"), startDate, endDate));
        } else if (startDate != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("timestamp"), startDate));
        } else if (endDate != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("timestamp"), endDate));
        }

        if (month != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.function("MONTH", Integer.class, root.get("timestamp")), month));
        }
        if (year != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.function("YEAR", Integer.class, root.get("timestamp")), year));
        }

        return transactionRepository.findAll(spec);
    }
}
