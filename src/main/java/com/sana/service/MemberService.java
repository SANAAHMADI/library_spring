package com.sana.service;

import com.sana.dto.member.MemberCreateRequestDto;
import com.sana.dto.member.MemberResponseDto;
import com.sana.dto.member.MemberUpdateRequestDto;

import java.util.List;

public interface MemberService {

    void validateMember(Long memberId);

    MemberResponseDto registerMember(MemberCreateRequestDto request);

    List<MemberResponseDto> getAllMembers();

    MemberResponseDto getMemberById(Long id);

    MemberResponseDto updateMember(MemberUpdateRequestDto request);

    void deleteMember(Long id);
}
