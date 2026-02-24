package com.Project.Online.Banking.Application.Models.DTOS;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class YonoLoginResponse {
    private String token;
    private String yonoId;
    private String username;
    private String customerId;
    private BigDecimal balance;
    private String welcomeMessage;
}
