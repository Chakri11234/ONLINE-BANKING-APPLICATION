package com.Project.Online.Banking.Application.Service.YonoServices;

import com.Project.Online.Banking.Application.Models.YonoModels.YonoUser;
import com.Project.Online.Banking.Application.Repositories.YonoRepositories.YonoUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class YonoUserDetailsService implements UserDetailsService {
    private YonoUserRepository yonoUserRepo;

    @Autowired
    public YonoUserDetailsService(YonoUserRepository yonoUserRepo) {
        this.yonoUserRepo = yonoUserRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        YonoUser yonoUser = yonoUserRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        System.out.println("Found user name " + yonoUser.getUsername());
        return yonoUser;
    }
}
