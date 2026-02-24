package com.Project.Online.Banking.Application.Models.DTOS;

import lombok.*;
import org.springframework.stereotype.Service;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangeMpinRequest {
    private String oldMpin;
    private String newMpin;
}
