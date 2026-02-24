package com.Project.Online.Banking.Application.Service.HomeService;

import com.Project.Online.Banking.Application.Models.DTOS.YonoRegisterRequest;
import com.Project.Online.Banking.Application.Models.YonoModels.YonoUser;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.AccountRepository;
import com.Project.Online.Banking.Application.Repositories.ExistingBankRecords.CustomerRepository;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SignupService {

    private CustomerRepository customerRepository;
    private AccountRepository accountRepository;
    private YonoUserRepository yonoUserRepository;
    private PasswordEncoder encoder;

    @Autowired
    public SignupService(PasswordEncoder encoder,CustomerRepository customerRepository, AccountRepository accountRepository,YonoUserRepository yonoUserRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.yonoUserRepository = yonoUserRepository;
        this.encoder = encoder;
    }

    public boolean checkByMobile(String phone) {
        return customerRepository.existsByPhone(phone);
    }

    public boolean checkByEmail(String email) {
        return customerRepository.existsByEmail(email);
    }
    public boolean checkbycustomerid(String customer_id) {
        return accountRepository.findYonoregisteredByCustomer_CustomerId(customer_id);
    }
    public String newuserregistration(YonoRegisterRequest signupRequest) {
        if(checkByMobile(signupRequest.getPhone())) {
            if(!checkbycustomerid(signupRequest.getCustomerId())) {
                YonoUser user = new YonoUser();
                user.setCustomerId(signupRequest.getCustomerId());
                user.setUsername(signupRequest.getUsername());
                user.setPassword(encoder.encode(signupRequest.getPassword()));
                user.setMpin(encoder.encode(signupRequest.getMpin()));

                yonoUserRepository.save(user);
                accountRepository.updateYonoRegisteredByCustomerId(signupRequest.getCustomerId(), true);
                return "Successfully registered";
            }else{
                return "Already registered please login";
            }
        }else{
            return "Not registered with this mobile number please try again with registered number..";
        }
    }
}
