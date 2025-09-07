package com.invocegeneratror.invoicegenerator.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")
public class User {
    @Id
    String id;
    @Indexed(unique = true)
    String username;
    String name;
    @Indexed(unique = true)
    String email;
    String password;
    String confirmPassword;
}
