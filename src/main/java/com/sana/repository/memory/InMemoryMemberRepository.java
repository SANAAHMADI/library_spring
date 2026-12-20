package com.sana.repository.memory;

import com.sana.repository.MemberRepository;
import com.sana.model.Member;

import java.util.*;

public class InMemoryMemberRepository implements MemberRepository {

    private final Map<Long, Member> members = new LinkedHashMap<>();

    @Override
    public void save(Member member) {

        if (members.putIfAbsent(member.getId(), member) != null) {
            throw new IllegalArgumentException(
                    "Member ID already exists"
            );
        }
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }

    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(members.get(id));
    }

    @Override
    public boolean exists(Long id) {
        return members.containsKey(id);
    }

    @Override
    public boolean update(Member member) {
        if (!members.containsKey(member.getId())) {
            return false;
        }

        members.put(member.getId(), member);
        return true;
    }

    @Override
    public boolean deleteById(Long id) {
        return members.remove(id) != null;
    }

}


