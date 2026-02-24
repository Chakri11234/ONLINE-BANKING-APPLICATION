package com.Project.Online.Banking.Application.Models.DTOS;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class YonoLoginRequest {
    private String username;
    private String password;  // lowercase 'p'
}
