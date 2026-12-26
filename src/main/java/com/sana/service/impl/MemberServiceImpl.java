
package com.sana.service.impl;

import com.sana.repository.MemberRepository;
import com.sana.service.MemberService;
import com.sana.dto.member.MemberCreateRequestDto;
import com.sana.dto.member.MemberResponseDto;
import com.sana.dto.member.MemberUpdateRequestDto;
import com.sana.exception.LibraryExceptions.LibraryException;
import com.sana.model.Member;
import com.sana.service.validator.MemberValidator;
import com.sana.util.LibraryIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import com.sana.exception.LibraryExceptions.MemberNotFoundException;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final LibraryIdGenerator idGenerator;
    private final MemberValidator memberValidator;

    public MemberServiceImpl(
            MemberRepository memberRepository,
            @Qualifier("memberIdGenerator") LibraryIdGenerator idGenerator, MemberValidator memberValidator) {

        this.memberRepository = memberRepository;
        this.idGenerator = idGenerator;
        this.memberValidator = memberValidator;
    }


    @Override
    public void validateMember(Long memberId) {

        if (!memberRepository.exists(memberId)) {
            throw new MemberNotFoundException(
                    "Member not found with ID: " + memberId
            );
        }
    }

    @Override
    public MemberResponseDto registerMember(MemberCreateRequestDto request) {

        validateMemberCreate(request);

        Long id = idGenerator.nextId();

        Member member = new Member(
                id,
                request.getName().trim(),
                request.getFamily().trim(),
                request.getAge()
        );

        memberRepository.save(member);

        return new MemberResponseDto(
                member.getId(),
                member.getName(),
                member.getFamily(),
                member.getAge()
        );
    }

    @Override
    public List<MemberResponseDto> getAllMembers() {

        return memberRepository.findAll()
                .stream()
                .map(member -> new MemberResponseDto(
                        member.getId(),
                        member.getName(),
                        member.getFamily(),
                        member.getAge()
                ))
                .toList();
    }

    @Override
    public MemberResponseDto getMemberById(Long id) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException(
                                "Member not found with ID: " + id
                        )
                );

        return new MemberResponseDto(
                member.getId(),
                member.getName(),
                member.getFamily(),
                member.getAge()
        );
    }

    @Override
    public MemberResponseDto updateMember(MemberUpdateRequestDto request) {

        validateMemberUpdate(request);

        Member member = memberRepository.findById(request.getId())
                .orElseThrow(() ->
                        new MemberNotFoundException(
                                "Member not found with ID: " + request.getId()
                        )
                );

        member.setName(request.getName().trim());
        member.setFamily(request.getFamily().trim());
        member.setAge(request.getAge());

        memberRepository.update(member);

        return new MemberResponseDto(
                member.getId(),
                member.getName(),
                member.getFamily(),
                member.getAge()
        );
    }

    @Override
    public void deleteMember(Long id) {

        if (!memberRepository.deleteById(id)) {
            throw new MemberNotFoundException(
                    "Member not found with ID: " + id
            );
        }
    }

    private void validateMemberCreate(MemberCreateRequestDto request) {

        if (request == null) {
            throw new LibraryException("Member request cannot be null.");
        }

        memberValidator.validateRequiredField(request.getName(), "Name");
        memberValidator.validateLength(request.getName(), 150, "Name");

        memberValidator.validateRequiredField(request.getFamily(), "Family");
        memberValidator.validateLength(request.getFamily(), 100, "Family");

        memberValidator.validateAge(request.getAge());
    }
    private void validateMemberUpdate(MemberUpdateRequestDto request) {

        if (request == null) {
            throw new LibraryException("Member request cannot be null.");
        }

        memberValidator.validateRequiredField(request.getName(), "Name");
        memberValidator.validateLength(request.getName(), 150, "Name");

        memberValidator.validateRequiredField(request.getFamily(), "Family");
        memberValidator.validateLength(request.getFamily(), 100, "Family");

        memberValidator.validateAge(request.getAge());
    }
}
