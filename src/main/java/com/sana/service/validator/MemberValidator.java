
package com.sana.service.validator;

import com.sana.exception.LibraryExceptions.InvalidMemberException;
import org.springframework.stereotype.Component;

@Component
public class MemberValidator {

    public void validateRequiredField(String value, String fieldName) {

        if (value == null || value.isBlank()) {
            throw new InvalidMemberException(
                    fieldName + " cannot be empty!"
            );
        }
    }

    public void validateLength(
            String value,
            int maxLength,
            String fieldName
    ) {

        if (value.trim().length() > maxLength) {
            throw new InvalidMemberException(
                    fieldName + " cannot exceed " + maxLength + " characters!"
            );
        }
    }

    public void validateAge(int age) {

        if (age < 18 || age > 120) {
            throw new InvalidMemberException(
                    "Age must be between 18 and 120!"
            );
        }
    }
}
