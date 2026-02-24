package com.Project.Online.Banking.Application.KAFKA.Service;

import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionEvent;
import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionRequest;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class  TransactionProducer{

    private final AccountRepository accountRepository;
    private final YonoUserRepository yonoUserRepository;
    private final KafkaTemplate<String, TransactionEvent> kafkaTemplate;
    private final PasswordEncoder encoder;

    @Autowired
    public TransactionProducer(KafkaTemplate<String, TransactionEvent> kafkaTemplate, AccountRepository accountRepository, YonoUserRepository yonoUserRepository, PasswordEncoder encoder) {
        this.kafkaTemplate = kafkaTemplate;
        this.accountRepository = accountRepository;
        this.yonoUserRepository = yonoUserRepository;
        this.encoder = encoder;
    }

    public String publishTransaction(UserDetails userDetails, TransactionEvent event, TransactionRequest transactionRequest) {
        String dbMpin = yonoUserRepository.getMpin(userDetails.getUsername());
        if(encoder.matches(transactionRequest.getMpin(), dbMpin)) {
            kafkaTemplate.send("transaction-topic", event);
            return "Transaction initiated: " + event.getTransactionId();
        }else{
            return "invlid mpin";
        }
    }
}

