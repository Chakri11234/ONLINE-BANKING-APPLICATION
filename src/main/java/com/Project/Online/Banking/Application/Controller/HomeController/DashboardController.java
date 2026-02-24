package com.Project.Online.Banking.Application.Controller.HomeController;

import com.Project.Online.Banking.Application.Models.DTOS.*;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.CustomerRepository;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import com.Project.Online.Banking.Application.Service.HomeService.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/home/dashboard")
public class DashboardController {

    private AccountRepository accountRepository;
    private YonoUserRepository yonoUserRepository;
    private CustomerRepository customerRepository;
    private LoginService loginService;

    @Autowired
    public DashboardController(LoginService loginService,AccountRepository accountRepository,CustomerRepository customerRepository, YonoUserRepository yonoUserRepository) {
        this.accountRepository = accountRepository;
        this.yonoUserRepository = yonoUserRepository;
        this.customerRepository = customerRepository;
        this.loginService = loginService;
    }

    @GetMapping("/balance")
    public ResponseEntity<BigDecimal> getBalance(@AuthenticationPrincipal UserDetails userDetails) {
        String username = userDetails.getUsername();
        String customerId = yonoUserRepository.findCustomerIdByUsername(username);
        BigDecimal balance = accountRepository.getBalanceByCustomerId(customerId);
        return ResponseEntity.ok(balance);
    }

    @PostMapping("/update/email")
    public ResponseEntity<String> updateEmail(@RequestBody NewEmailRequest newEmail, @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(loginService.updateEmail(newEmail.getEmail(), userDetails));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @PostMapping("/update/mobilenumber")
    public ResponseEntity<String> updateMobileNumber(
            @RequestBody PhoneRequest phone,
            @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(loginService.updateMobileNumber(phone.getPhone(), userDetails));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @GetMapping("/profile")
    public ResponseEntity<YonoProfileResponce> getprofiledetails(@AuthenticationPrincipal UserDetails userDetails) {

        String username = userDetails.getUsername();
        String customerid = yonoUserRepository.findCustomerIdByUsername(username);

        YonoProfileProjection profile = customerRepository.findProfileByCustomerId(customerid);
        YonoProfileResponce response = new YonoProfileResponce();
        response.setCustomerId(profile.getCustomerId());
        response.setFullName(profile.getFullName());
        response.setEmail(profile.getEmail());
        response.setPhone(profile.getPhone());
        response.setAccountNumber(profile.getAccountNumber());
        response.setBranch(profile.getBranch());
        response.setIfscCode(profile.getIfscCode());
        response.setAccountType(profile.getAccountType());
        response.setOpenedAt(profile.getOpenedAt());
        response.setStatus(profile.getStatus());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/cahngepassword")
    public ResponseEntity<String> ChangePasswordoflogin(@RequestBody ChangePasswordRequest changePasswordRequest, @AuthenticationPrincipal UserDetails userDetails) {
       try {
           return ResponseEntity.ok(loginService.changePasswordoflogin(changePasswordRequest,userDetails));
       }catch (Exception e) {
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong " + e.getMessage());
       }
    }

    @PostMapping("/changempin")
    public ResponseEntity<String> changempin(@RequestBody ChangeMpinRequest changeMpinRequest, @AuthenticationPrincipal UserDetails userDetails) {
        try {
            return ResponseEntity.ok(loginService.changeMpin(changeMpinRequest,userDetails));
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong " + e.getMessage());
        }
    }
}


