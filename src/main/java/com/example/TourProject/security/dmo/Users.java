package com.example.TourProject.security.dmo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Users {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @NotBlank(message = "username cannot be blank")
    @Size(min = 4,message = "Username cannot be less than 4 character(s)")
    @Size(max = 120,message = "username cannot exceed 120 characters")
    @Column(name = "username",length = 120,nullable = false,unique = true)
    private String username;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 6,message = "Password cannot be less than 6 characters")
    @Size(max = 72, message = "Password cannot exceed 72 characters")
    @Column(name = "password",length = 225,nullable = false)
    private String password;

    @Setter
    private String role;

    public Users(Long id,String username,String password,String role) {
        this.id = id;
        setUsername(username);
        setPassword(password);
        this.role = role;
    }
    // setter for username and password
    public void setUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username cannot be blank");
        }
        this.username = username;
    }
    public void setPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be blank");
        }
        this.password = password;
    }
}
