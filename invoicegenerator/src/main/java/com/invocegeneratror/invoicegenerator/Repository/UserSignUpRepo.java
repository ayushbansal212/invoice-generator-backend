package com.invocegeneratror.invoicegenerator.Repository;

import com.invocegeneratror.invoicegenerator.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserSignUpRepo extends MongoRepository<User, String> {

    public User findByUsername(String username);

    public User findByEmail(String email);
}
