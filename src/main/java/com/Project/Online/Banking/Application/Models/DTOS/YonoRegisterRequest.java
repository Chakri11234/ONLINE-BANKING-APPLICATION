package com.Project.Online.Banking.Application.Models.DTOS;

import lombok.*;
import org.springframework.web.bind.annotation.RequestParam;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class YonoRegisterRequest {

//    @NotBlank(message = "Customer ID is required")
    private String customerId;

//    @NotBlank(message = "Username is required")
    private String username;

//    @NotBlank(message = "Password is required")
//    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

//    @NotBlank(message = "MPIN is required")
//    @Size(min = 6, max = 6, message = "MPIN must be 6 digits")
    private String mpin;


    private String phone;
}