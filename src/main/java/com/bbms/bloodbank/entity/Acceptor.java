package com.bbms.bloodbank.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "acceptors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Acceptor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String location;

    // Authentication (simple; hash for production)
    @Column(nullable = false)
    private String password;
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
