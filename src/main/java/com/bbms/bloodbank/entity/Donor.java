package com.bbms.bloodbank.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "donors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String location;

    @Column(name = "blood_group")
    private String bloodGroup;

    private Integer age;
    private String gender;

    // Authentication (simple - for demo; consider hashing in real app)
    @Column(nullable = false)
    private String password;

    // whether donor is currently available to donate
    @Column(nullable = false)
    private boolean available = true;

    // Role: DONOR or ADMIN
    @Column(nullable = false)
    private String role = "DONOR";

    // manual getters/setters (for compatibility if Lombok not working)
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

}
