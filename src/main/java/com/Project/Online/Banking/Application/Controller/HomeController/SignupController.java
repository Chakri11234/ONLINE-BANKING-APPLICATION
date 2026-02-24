package com.Project.Online.Banking.Application.Controller.HomeController;


import com.Project.Online.Banking.Application.Models.DTOS.Email;
import com.Project.Online.Banking.Application.Models.DTOS.PhoneRequest;
import com.Project.Online.Banking.Application.Models.DTOS.YonoRegisterRequest;
import com.Project.Online.Banking.Application.Service.HomeService.SignupService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//     /home/signup/check-mobile
//     /home/signup/register

@RestController
@RequestMapping("/home/signup")
@RequiredArgsConstructor
public class SignupController {
    private SignupService signupService;

    @Autowired
    public SignupController(SignupService signupService) {
        this.signupService = signupService;
    }

    @PostMapping("/check-mobile")
    public ResponseEntity<?> checkMobile(@RequestBody PhoneRequest phone ) {
        boolean exists = signupService.checkByMobile(phone.getPhone());
        if(exists) {
            return ResponseEntity.ok("Mobile found. Proceed to login.");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Mobile not registered with bank.");
        }

    }

    @PostMapping("/check-email")
    public ResponseEntity<?> checkEmail(@RequestBody Email email) {
        boolean exists = signupService.checkByEmail(email.getEmail());

        if (exists) {
            return ResponseEntity.ok("Email found. Proceed to login.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Email not registered with bank.");
        }
    }
    @PostMapping("/register")
    public ResponseEntity<String> registernewuserbyaccountdetails(
            @RequestBody YonoRegisterRequest signupRequest) {
        try {
            String result = signupService.newuserregistration(signupRequest);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
