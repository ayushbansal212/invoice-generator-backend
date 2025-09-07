package com.invocegeneratror.invoicegenerator.Service;

import com.invocegeneratror.invoicegenerator.Entity.User;
import com.invocegeneratror.invoicegenerator.Repository.UserSignUpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserSignupService {
    public BCryptPasswordEncoder bCryptPasswordEncoder= new BCryptPasswordEncoder(12);
    @Autowired
    UserSignUpRepo userLoginRepo;
    public User saveUser(User user){
        String bcryptedPassword=bCryptPasswordEncoder.encode(user.getPassword());
        user.setPassword(bcryptedPassword);
        user.setConfirmPassword(bcryptedPassword);
        return userLoginRepo.save(user);
    }
    @Autowired
    MyUserDetailsService myUserDetailsService;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    public User getUser() {
        User user= (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return user;
    }
}
