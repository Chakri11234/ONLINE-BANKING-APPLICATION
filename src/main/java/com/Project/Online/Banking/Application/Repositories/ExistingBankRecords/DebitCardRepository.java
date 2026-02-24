package com.Project.Online.Banking.Application.Repositories.ExistingBankRecords;

import com.Project.Online.Banking.Application.Models.ExistingBankRecordsModels.DebitCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DebitCardRepository extends JpaRepository<DebitCard, String> {
    Optional<DebitCard> findByCardNumber(String cardNumber);
    Optional<DebitCard> findByAccount_AccountNumber(String accountNumber);
    boolean existsByCardNumber(String cardNumber);
}
