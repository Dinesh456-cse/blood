package com.bbms.bloodbank.dto.acceptor;

import com.bbms.bloodbank.dto.shared.BasicUserInfoDto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcceptorResponseDto {
    private Long id;
    private BasicUserInfoDto userInfo;
    private String bloodGroup;
    private String hospitalName;
}
