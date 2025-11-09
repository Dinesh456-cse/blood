package com.bbms.bloodbank.dto.hospital;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalRequestDto {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String city;
}
