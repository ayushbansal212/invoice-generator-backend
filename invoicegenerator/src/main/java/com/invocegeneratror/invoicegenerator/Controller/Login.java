package com.invocegeneratror.invoicegenerator.Controller;

import com.invocegeneratror.invoicegenerator.Entity.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Login {
    @GetMapping("/user")
    public String loggedInUser(){
        return "hello";
    }

}
