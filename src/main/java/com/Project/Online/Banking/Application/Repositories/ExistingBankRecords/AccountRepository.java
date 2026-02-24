package com.Project.Online.Banking.Application.Repositories.ExistingBankRecords;

import com.Project.Online.Banking.Application.Models.ExistingBankRecordsModels.Account;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, String> {
    List<Account> findByCustomer_CustomerId(String customerId);
    Optional<Account> findByAccountNumber(String accountNumber);
    boolean existsByAccountNumber(String accountNumber);
    @Query("SELECT a.yonoregistered FROM Account a WHERE a.customer.customerId = :customerId")
    Boolean findYonoregisteredByCustomer_CustomerId(@Param("customerId") String customerId);

    @Query("SELECT a.balance FROM Account a WHERE a.customer.customerId = :customerId")
    BigDecimal getBalanceByCustomerId(@Param("customerId") String customerId);

    @Modifying
    @Transactional
    @Query("UPDATE Account a SET a.yonoregistered = :status WHERE a.customer.customerId = :customerId")
    void updateYonoRegisteredByCustomerId(@Param("customerId") String customerId, @Param("status") boolean status);


    @Modifying
    @Transactional
    @Query("UPDATE Account a SET a.balance = a.balance - :amount WHERE a.accountNumber = :accountNumber")
    void deductBalance(@Param("accountNumber") String accountNumber, @Param("amount") BigDecimal amount);

    @Modifying
    @Transactional
    @Query("UPDATE Account a SET a.balance = a.balance + :amount WHERE a.accountNumber = :accountNumber")
    void addBalance(@Param("accountNumber") String accountNumber, @Param("amount") BigDecimal amount);

    @Query("SELECT a.balance FROM Account a WHERE a.accountNumber = :accountNumber")
    BigDecimal getBalanceByAccountNumber(@Param("accountNumber") String accountNumber);

    @Query("SELECT a.accountNumber FROM Account a WHERE a.customer.customerId = :customerId")
    String findAccountNumberByCustomerId(@Param("customerId") String customerId);

}
