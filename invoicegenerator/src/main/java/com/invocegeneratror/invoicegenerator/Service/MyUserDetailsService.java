package com.invocegeneratror.invoicegenerator.Service;

import com.invocegeneratror.invoicegenerator.Entity.User;
import com.invocegeneratror.invoicegenerator.Repository.UserSignUpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    UserSignUpRepo userLoginRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user= userLoginRepo.findByUsername(username);
        if(user==null){
            user=userLoginRepo.findByEmail(username);
        }
        if(user==null){
            throw new UsernameNotFoundException("no user exists");
        }
        return (new MyUserDetail(user));
    }
}
