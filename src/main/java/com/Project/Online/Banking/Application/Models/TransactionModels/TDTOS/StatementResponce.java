package com.Project.Online.Banking.Application.Models.TransactionModels.TDTOS;

import com.Project.Online.Banking.Application.Models.TransactionModels.TEnums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatementResponce {
    private String transactionId;
    private String toAccountNumber;
    private BigDecimal amount;
    private TransactionStatus status;
    private String description;
    private LocalDateTime transactedAt;
}