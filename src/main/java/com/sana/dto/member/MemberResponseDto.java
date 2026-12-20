
package com.sana.dto.member;

public class MemberResponseDto {

    private final Long id;
    private final String name;
    private final String family;
    private final int age;

    public MemberResponseDto(
            Long id,
            String name,
            String family,
            int age) {

        this.id = id;
        this.name = name;
        this.family = family;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Member ID: " + id +
                "\nName: " + name +
                "\nFamily: " + family +
                "\nAge: " + age;
    }
}
