package com.bbms.bloodbank.dto.shared;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BasicUserInfoDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
}

