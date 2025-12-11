package com.maiven.dto.response.member;

import com.maiven.domain.member.MemberRole;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MemberResponse {
    private Long id;
    private String email;
    private String name;
    private String phone;
    private MemberRole role;
}
