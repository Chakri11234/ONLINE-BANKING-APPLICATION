package com.Project.Online.Banking.Application.Models.DTOS;

import com.Project.Online.Banking.Application.Models.Enums.AccountStatus;
import com.Project.Online.Banking.Application.Models.Enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class YonoProfileResponce {

    public YonoProfileResponce(String customerId, String fullName, String email, String phone,
                               String accountNumber, String branch, String ifscCode,
                               AccountType accountType, AccountStatus status, LocalDateTime openedAt) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.ifscCode = ifscCode;
        this.accountType = accountType;
        this.status = status;
        this.openedAt = openedAt;
    }
    private String customerId;
    private String fullName;
    private String email;
    private String phone;
    private String accountNumber;
    private String branch;
    private String ifscCode;
    private AccountType accountType;
    private AccountStatus status;
    private LocalDateTime openedAt;
}

