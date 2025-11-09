package com.bbms.bloodbank.dto.donor;

import com.bbms.bloodbank.dto.shared.BasicUserInfoDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonorResponseDto {
    private Long id;
    private BasicUserInfoDto userInfo;
    private String bloodGroup;
    private boolean available;
}