package com.Project.Online.Banking.Application.Service.HomeService;

import com.Project.Online.Banking.Application.Models.DTOS.*;
import com.Project.Online.Banking.Application.Models.Enums.AccountStatus;
import com.Project.Online.Banking.Application.Models.Enums.AccountType;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.CustomerRepository;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import com.Project.Online.Banking.Application.Service.JwtService.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Service
public class LoginService {

    private AuthenticationManager authenticationManager;
    private AccountRepository accountRepository;
    private YonoUserRepository yonoUserRepository;
    private JwtService jwtService;
    private CustomerRepository customerRepository;
    private PasswordEncoder encoder;

    @Autowired
    public LoginService(PasswordEncoder encoder,CustomerRepository customerRepository,JwtService jwtService,AuthenticationManager authenticationManager,AccountRepository accountRepository,YonoUserRepository yonoUserRepository) {
        this.authenticationManager = authenticationManager;
        this.accountRepository = accountRepository;
        this.yonoUserRepository = yonoUserRepository;
        this.jwtService = jwtService;
        this.customerRepository = customerRepository;
        this.encoder = encoder;
    }

    public YonoLoginResponse loginverify(YonoLoginRequest yonoLoginRequest) {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(yonoLoginRequest.getUsername(),yonoLoginRequest.getPassword()));
        if(auth.isAuthenticated()) {
            YonoLoginResponse response = new YonoLoginResponse();
            response.setUsername(yonoLoginRequest.getUsername());
            response.setBalance(accountRepository.getBalanceByCustomerId(yonoUserRepository.findCustomerIdByUsername(yonoLoginRequest.getUsername())));
            response.setCustomerId(yonoUserRepository.findCustomerIdByUsername(yonoLoginRequest.getUsername()));
            response.setYonoId(yonoUserRepository.findYonoIdByUsername(yonoLoginRequest.getUsername()));
            response.setWelcomeMessage("welcome dear user manage all the need from one click");
            response.setToken(jwtService.generatetoken(yonoLoginRequest.getUsername()));
            return response;
        }
        return null;
    }
    public String updateMobileNumber(String phone,UserDetails userDetails) {
        try {
            String customerId = yonoUserRepository.findCustomerIdByUsername(userDetails.getUsername());
            customerRepository.updateMobileNumberByCustomerId(customerId,phone);
            return ("Mobile Number Updated");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()).toString();
        }
    }

    public String updateEmail(String Email,UserDetails userDetails) {
        try {
            String customerId = yonoUserRepository.findCustomerIdByUsername(userDetails.getUsername());
            customerRepository.updateEmailByCustomerId(customerId, Email);
            return ("Email updated");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage()).toString();
        }

    }
    public YonoProfileResponce getprofiledetails( UserDetails userDetails) {
        YonoProfileResponce response = new YonoProfileResponce();
        String username = userDetails.getUsername();
        String customerid = yonoUserRepository.findCustomerIdByUsername(username);
        customerRepository.findProfileByCustomerId(customerid);
        System.out.println("Profile: " + response);
        return response;
    }
    public String changePasswordoflogin(ChangePasswordRequest changePasswordRequest, UserDetails userDetails) {
        String username = userDetails.getUsername();
        String oldPassword = changePasswordRequest.getOldPassword();
        String dbPassword = yonoUserRepository.getPassword(username);

        if(encoder.matches(oldPassword, dbPassword)) {
            yonoUserRepository.updatePasswordByUsername(username, encoder.encode(changePasswordRequest.getNewPassword()));
            return "Password changed successfully";
        } else {
            return "Invalid password — enter valid credentials";
        }
    }

    public String changeMpin(ChangeMpinRequest changeMpinRequest, UserDetails userDetails) {
            System.out.println("Old mpin: " + changeMpinRequest.getOldMpin());
            System.out.println("New mpin: " + changeMpinRequest.getNewMpin());
            String username = userDetails.getUsername();
            String oldmpin = changeMpinRequest.getOldMpin();
            String dbmpin = yonoUserRepository.getMpin(username);
            System.out.println("DB mpin: " + dbmpin);

        if(encoder.matches(oldmpin, dbmpin)) {
            yonoUserRepository.updateMpinByUsername(username, encoder.encode(changeMpinRequest.getNewMpin()));
            return "Mpin changed successfully";
        } else {
            return "Invalid Mpin";
        }
    }

}


















//private String token;-
//private String yonoId;-
//private String username;-
//private String customerId;-
//private BigDecimal balance;-
//private String welcomeMessage;-
