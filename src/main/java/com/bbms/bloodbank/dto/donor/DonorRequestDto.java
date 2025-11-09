package com.bbms.bloodbank.dto.donor;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonorRequestDto {
    private String fullName;
    private String email;
    private String phone;
    private String bloodGroup;
    private String city;
    private boolean available;
}
