package com.Project.Online.Banking.Application.Repositories.TransactionRepos;

import com.Project.Online.Banking.Application.Models.TransactionModels.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepo extends JpaRepository<Transaction,String> {

    @Query("SELECT t FROM Transaction t WHERE t.fromAccountNumber = :accountNumber OR t.toAccountNumber = :accountNumber ORDER BY t.transactedAt DESC LIMIT 10")
    List<Transaction> findAllByAccountNumber(@Param("accountNumber") String accountNumber);
}
