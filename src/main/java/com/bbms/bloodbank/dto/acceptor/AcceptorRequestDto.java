package com.bbms.bloodbank.dto.acceptor;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcceptorRequestDto {
    private String fullName;
    private String email;
    private String phone;
    private String bloodGroup;
    private String city;
    private String hospitalName;
}