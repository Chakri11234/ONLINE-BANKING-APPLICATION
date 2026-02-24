package com.Project.Online.Banking.Application.Controller.HomeController;

import com.Project.Online.Banking.Application.Models.Enums.AccountStatus;
import com.Project.Online.Banking.Application.Models.Enums.AccountType;

import java.time.LocalDateTime;

public interface YonoProfileProjection {
    String getCustomerId();
    String getFullName();
    String getEmail();
    String getPhone();
    String getAccountNumber();
    String getBranch();
    String getIfscCode();
    AccountType getAccountType();      // Enum not String
    AccountStatus getStatus();          // Enum not String
    LocalDateTime getOpenedAt();        // LocalDateTime not String
}
