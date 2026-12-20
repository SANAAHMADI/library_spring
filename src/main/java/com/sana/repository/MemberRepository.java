package com.sana.repository;

import com.sana.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {

    void save(Member member);

    List<Member> findAll();

    boolean exists(Long id);

    boolean update(Member member);

    boolean deleteById(Long id);

    Optional<Member> findById(Long id);
}
