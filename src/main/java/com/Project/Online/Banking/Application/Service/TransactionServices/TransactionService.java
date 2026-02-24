package com.Project.Online.Banking.Application.Service.TransactionServices;

import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionEvent;
import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionRequest;
import com.Project.Online.Banking.Application.KAFKA.Service.TransactionProducer;
import com.Project.Online.Banking.Application.Models.TransactionModels.TDTOS.StatementResponce;
import com.Project.Online.Banking.Application.Models.TransactionModels.Transaction;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.TransactionRepos.TransactionRepo;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    private YonoUserRepository yonoUserRepository;
    private AccountRepository accountRepository;
    private TransactionProducer transactionProducer;
    private PasswordEncoder encoder;
    private TransactionRepo transactionRepo;

    @Autowired
    public TransactionService(TransactionRepo transactionRepo,PasswordEncoder encoder,YonoUserRepository yonoUserRepository, TransactionProducer transactionProducer,AccountRepository accountRepository) {
        this.yonoUserRepository = yonoUserRepository;
        this.accountRepository = accountRepository;
        this.transactionProducer =transactionProducer;
        this.encoder = encoder;
        this.transactionRepo = transactionRepo;
    }

    public String transfer( TransactionRequest request, UserDetails userDetails) {
        String customerId = yonoUserRepository.findCustomerIdByUsername(userDetails.getUsername());
        String fromAccountNumber = accountRepository.findAccountNumberByCustomerId(customerId);
        if(accountRepository.existsByAccountNumber(request.getToAccountNumber())) {
            TransactionEvent event = new TransactionEvent();
            event.setFromAccountNumber(fromAccountNumber);
            event.setToAccountNumber(request.getToAccountNumber());
            event.setAmount(request.getAmount());
            event.setDescription(request.getDescription());
            event.setTransactionId("TXN" + System.currentTimeMillis());

            return transactionProducer.publishTransaction(userDetails, event, request);
        }
        else{
            return "Receiver account not found or invalid account details";
        }
    }
    public List<StatementResponce> getlast10transaction(UserDetails userDetails) {
        List<Transaction> transactions = new ArrayList<>();
        String username = userDetails.getUsername();
        String custid = yonoUserRepository.findCustomerIdByUsername(username);
        String selfaccountnumber = accountRepository.findAccountNumberByCustomerId(custid);
        transactions =  transactionRepo.findAllByAccountNumber(selfaccountnumber);
        List<StatementResponce> response = new ArrayList<>();
        for(Transaction t : transactions) {
            StatementResponce s = new StatementResponce();
            s.setTransactionId(t.getTransactionId());
            s.setToAccountNumber(t.getToAccountNumber());
            s.setAmount(t.getAmount());
            s.setStatus(t.getStatus());
            s.setDescription(t.getDescription());
            s.setTransactedAt(t.getTransactedAt());
            response.add(s);
        }
        return response;
    }
}
