
package com.sana.service.impl;

import com.sana.repository.MemberRepository;
import com.sana.service.MemberService;
import com.sana.dto.member.MemberCreateRequestDto;
import com.sana.dto.member.MemberResponseDto;
import com.sana.dto.member.MemberUpdateRequestDto;
import com.sana.exception.LibraryExceptionHandler.LibraryException;
import com.sana.model.Member;
import com.sana.util.LibraryIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final LibraryIdGenerator idGenerator;

    public MemberServiceImpl(
            MemberRepository memberRepository,
            @Qualifier("memberIdGenerator") LibraryIdGenerator idGenerator) {

        this.memberRepository = memberRepository;
        this.idGenerator = idGenerator;
    }


    @Override
    public void validateMember(Long memberId) {

        if (!memberRepository.exists(memberId)) {
            throw new LibraryException(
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
                        new LibraryException("Member not found with ID: " + id)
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

        if (request == null) {
            throw new LibraryException("Member request cannot be null.");
        }

        Member member = memberRepository.findById(request.getId())
                .orElseThrow(() ->
                        new LibraryException(
                                "Member not found with ID: " + request.getId()
                        )
                );

        validateMemberUpdate(request);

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
            throw new LibraryException(
                    "Member not found with ID: " + id
            );
        }
    }

    private void validateMemberCreate(MemberCreateRequestDto request) {

        if (request == null) {
            throw new LibraryException("Member request cannot be null.");
        }

        if (request.getName() == null || request.getName().isBlank()) {
            throw new LibraryException("Name cannot be empty.");
        }

        if (request.getName().trim().length() > 150) {
            throw new LibraryException("Name cannot exceed 150 characters.");
        }

        if (request.getFamily() == null || request.getFamily().isBlank()) {
            throw new LibraryException("Family cannot be empty.");
        }

        if (request.getFamily().trim().length() > 100) {
            throw new LibraryException("Family cannot exceed 100 characters.");
        }

        if (request.getAge() < 18) {
            throw new LibraryException("Age cannot be less than 18.");
        }
    }

    private void validateMemberUpdate(MemberUpdateRequestDto request) {

        if (request.getName() == null || request.getName().isBlank()) {
            throw new LibraryException("Name cannot be empty.");
        }

        if (request.getName().trim().length() > 150) {
            throw new LibraryException("Name cannot exceed 150 characters.");
        }

        if (request.getFamily() == null || request.getFamily().isBlank()) {
            throw new LibraryException("Family cannot be empty.");
        }

        if (request.getFamily().trim().length() > 100) {
            throw new LibraryException("Family cannot exceed 100 characters.");
        }

        if (request.getAge() < 18) {
            throw new LibraryException("Age cannot be less than 18.");
        }
    }
}
