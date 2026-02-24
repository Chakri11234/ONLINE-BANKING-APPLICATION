package com.Project.Online.Banking.Application.Controller.TransactionControllers;

import com.Project.Online.Banking.Application.KAFKA.KafkaDTOS.TransactionRequest;
import com.Project.Online.Banking.Application.KAFKA.Service.TransactionProducer;
import com.Project.Online.Banking.Application.Models.TransactionModels.TDTOS.StatementResponce;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import com.Project.Online.Banking.Application.Service.TransactionServices.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transfer")
public class TransferController {


    private TransactionService transactionService;

    @Autowired
    public TransferController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping("/to")
    public ResponseEntity<String> transfer(
            @RequestBody TransactionRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(transactionService.transfer(request,userDetails));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/statement")
    public ResponseEntity<?> getlasttenstatement(@AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(transactionService.getlast10transaction(userDetails));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
