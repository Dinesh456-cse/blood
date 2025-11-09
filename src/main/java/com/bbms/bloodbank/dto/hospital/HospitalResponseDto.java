package com.bbms.bloodbank.dto.hospital;

import com.bbms.bloodbank.dto.shared.BasicUserInfoDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HospitalResponseDto {
    private Long id;
    private BasicUserInfoDto userInfo;
    private String address;
    private String city;
}
