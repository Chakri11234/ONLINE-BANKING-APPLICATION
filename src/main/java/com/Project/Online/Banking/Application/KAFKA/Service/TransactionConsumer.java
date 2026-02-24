package com.Project.Online.Banking.Application.KAFKA.Service;

import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionEvent;
import com.Project.Online.Banking.Application.Models.TransactionModels.TEnums.TransactionStatus;
import com.Project.Online.Banking.Application.Models.TransactionModels.Transaction;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.TransactionRepos.TransactionRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransactionConsumer {
    private final AccountRepository accountRepository;
    private final TransactionRepo transactionRepo;
    @Autowired
    public TransactionConsumer(AccountRepository accountRepository, TransactionRepo transactionRepo) {
        this.accountRepository = accountRepository;
        this.transactionRepo = transactionRepo;
    }
    @KafkaListener(topics = "transaction-topic",groupId = "transaction-group")
    @Transactional
    public void processTransaction(TransactionEvent event) {
        try {

            BigDecimal currentBalance = accountRepository.getBalanceByAccountNumber(event.getFromAccountNumber());
            if(currentBalance == null || currentBalance.compareTo(event.getAmount()) < 0) {
                saveTransaction(event,TransactionStatus.FAILED,"Insufficient Balance");
                return;
            }

            if(event.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                saveTransaction(event,TransactionStatus.FAILED,"Invalid Balance");
                return;
            }

            accountRepository.deductBalance(event.getFromAccountNumber(), event.getAmount());

            accountRepository.addBalance(event.getToAccountNumber(), event.getAmount());

            saveTransaction(event,TransactionStatus.SUCCESS,event.getDescription());
        } catch (Exception e) {
            saveTransaction(event, TransactionStatus.FAILED, e.getMessage());
        }

    }
    private void saveTransaction(TransactionEvent event, TransactionStatus status, String description) {
        Transaction transaction = new Transaction();
        transaction.setTransactionId(event.getTransactionId());
        transaction.setFromAccountNumber(event.getFromAccountNumber());
        transaction.setToAccountNumber(event.getToAccountNumber());
        transaction.setAmount(event.getAmount());
        transaction.setStatus(status);
        transaction.setDescription(description);
        transactionRepo.save(transaction);
    }
}
