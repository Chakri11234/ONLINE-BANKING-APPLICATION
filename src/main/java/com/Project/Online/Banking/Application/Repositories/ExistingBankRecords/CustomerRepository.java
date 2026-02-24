package com.Project.Online.Banking.Application.Repositories.ExistingBankRecords;

import com.Project.Online.Banking.Application.Controller.HomeController.YonoProfileProjection;
import com.Project.Online.Banking.Application.Models.DTOS.YonoProfileResponce;
import com.Project.Online.Banking.Application.Models.ExistingBankRecordsModels.Customer;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByPhone(String phone);
    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByAadhaarNumber(String aadhaarNumber);
    Optional<Customer> findByPanNumber(String panNumber);
    boolean existsByPhone(String phone);
    boolean existsByEmail(String email);

    @Modifying
    @Transactional
    @Query("UPDATE Customer c SET c.email = :newEmail WHERE c.customerId = :customerId")
    void updateEmailByCustomerId(@Param("customerId") String customerId, @Param("newEmail") String newEmail);

    @Modifying
    @Transactional
    @Query("UPDATE Customer c SET c.phone = :phone WHERE c.customerId = :customerId")
    void updateMobileNumberByCustomerId(@Param("customerId") String customerId, @Param("phone") String phone);

    @Query("SELECT c.customerId as customerId, c.fullName as fullName, c.email as email, c.phone as phone, a.accountNumber as accountNumber, a.branch as branch, a.ifscCode as ifscCode, a.accountType as accountType, a.status as status, a.openedAt as openedAt FROM Customer c JOIN Account a ON a.customer.customerId = c.customerId WHERE c.customerId = :customerId")
    YonoProfileProjection findProfileByCustomerId(@Param("customerId") String customerId);
}


//        @Query("SELECT new com.Project.Online.Banking.Application.Models.DTOS." +
//                "YonoProfileResponce(c.customerId, c.fullName, c.email, c.phone, " +
//                "a.accountNumber, a.branch, a.ifscCode, a.accountType, a.status, " +
//                "a.openedAt) FROM Customer c JOIN Account a ON a.customer.customerId = c.customerId" +
//                " WHERE c.customerId = :customerId")
//        YonoProfileResponce findProfileByCustomerId(@Param("customerId") String customerId);