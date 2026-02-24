package com.Project.Online.Banking.Application.Models.ExistingBankRecordsModels;

import com.Project.Online.Banking.Application.Models.Enums.CardStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Entity
@Table(name = "debit_cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DebitCard {

    @Id
    private String cardId;

    @ManyToOne
    @JoinColumn(name = "account_number", nullable = false)
    private Account account;

    @Column(unique = true, nullable = false)
    private String cardNumber;

    private LocalDate expiryDate;
    private String cvv;

    @Enumerated(EnumType.STRING)
    private CardStatus status = CardStatus.ACTIVE;
}
