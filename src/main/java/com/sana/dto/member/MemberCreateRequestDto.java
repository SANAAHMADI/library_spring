
package com.sana.dto.member;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MemberCreateRequestDto {

    @NotBlank
    private final String name;

    @NotBlank
    private final String family;

    @NotBlank
    @Min(1)
    @Max(120)
    private final int age;

    @JsonCreator
    public MemberCreateRequestDto(
            @JsonProperty("name") String name,
            @JsonProperty("family") String family,
            @JsonProperty("age") int age) {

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
