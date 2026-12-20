
package com.sana.controller;

import com.sana.dto.member.MemberCreateRequestDto;
import com.sana.dto.member.MemberResponseDto;
import com.sana.dto.member.MemberUpdateRequestDto;
import com.sana.service.MemberService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public ResponseEntity<MemberResponseDto> registerMember(
            @Valid @RequestBody MemberCreateRequestDto request) {

        MemberResponseDto response = memberService.registerMember(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<MemberResponseDto>> getAllMembers() {

        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponseDto> getMemberById(
            @PathVariable Long id) {

        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    @PutMapping
    public ResponseEntity<MemberResponseDto> updateMember(
            @Valid @RequestBody MemberUpdateRequestDto request) {

        return ResponseEntity.ok(memberService.updateMember(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(
            @PathVariable Long id) {

        memberService.deleteMember(id);

        return ResponseEntity.noContent().build();
    }
}
