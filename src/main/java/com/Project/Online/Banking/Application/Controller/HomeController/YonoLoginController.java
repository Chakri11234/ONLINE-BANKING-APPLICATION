package com.Project.Online.Banking.Application.Controller.HomeController;

import com.Project.Online.Banking.Application.Models.DTOS.YonoLoginRequest;
import com.Project.Online.Banking.Application.Models.DTOS.YonoLoginResponse;
import com.Project.Online.Banking.Application.Service.HomeService.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// /home/loginuser

@RestController
@RequestMapping("/home")
public class YonoLoginController {
    private final LoginService loginService;

    @Autowired
    public YonoLoginController(LoginService loginService) {
        this.loginService = loginService;
    }


    @PostMapping("/loginuser")
    public ResponseEntity<Object> loginuser(@RequestBody YonoLoginRequest loginRequest) {
        try {
            YonoLoginResponse response = loginService.loginverify(loginRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("invalid credentials");
        }
    }

}
