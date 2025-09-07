package com.invocegeneratror.invoicegenerator.Controller;

import com.invocegeneratror.invoicegenerator.Entity.User;
import com.invocegeneratror.invoicegenerator.Service.UserSignupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/signup")
@CrossOrigin(origins = "http://localhost:3000") // ✅ This allows React frontend access

public class UserSignUp {
    @Autowired
    UserSignupService userLoginService;
    @PostMapping("new")
    public User signup(@RequestBody User user){
        System.out.println("calling");
        return userLoginService.saveUser(user);
    }
    @GetMapping
    public User getuser(){
        return userLoginService.getUser();
    }

}
