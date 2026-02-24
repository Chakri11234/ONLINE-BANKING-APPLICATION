package com.Project.Online.Banking.Application.Models.ExistingBankRecordsModels;

import com.Project.Online.Banking.Application.Models.Enums.AccountStatus;
import com.Project.Online.Banking.Application.Models.Enums.AccountType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    private String accountNumber;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(nullable = false)
    private String branch;
    @Column(nullable = false)
    private String ifscCode;

    @Enumerated(EnumType.STRING)
    private AccountStatus status = AccountStatus.ACTIVE;

    @Column(columnDefinition = "boolean default false")
    private Boolean yonoregistered = false;

    @CreationTimestamp
    private LocalDateTime openedAt;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<DebitCard> debitCards;
}



