
package com.sana.dto.member;

public class MemberCreateRequestDto {

    private final String name;

    private final String family;

    private final int age;

    public MemberCreateRequestDto(
            String name,
            String family,
            int age) {

        this.name = name;
        this.family = family;
        this.age = age;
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
}
