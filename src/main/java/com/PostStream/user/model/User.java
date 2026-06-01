package com.PostStream.user.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "user")
public class User {
    @Id
  private String id;

    @NotBlank
    @Indexed(unique = true)
  private   String userName;

    @Indexed(unique = true)

    @Email(message = "Email is not valid")
    private String emailId;

    @Size(min = 6,message = "The password is must be of 6 digits")
   private
     String password;


   private Role roles;
}
