package com.javaprojects.blog.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDto {
    private int id;
    @NotEmpty
    @Size(min = 3, message = "name should be more than 3 characters")
    private String name;

    @Email
    @Pattern(regexp ="^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9]+$",message = "email must be valid")
    private String email;

    @NotEmpty
    @Size( min = 3, max = 10, message = "password must be of 3 chars and max of 10 chars")
    private String password;

    private String about;
}
