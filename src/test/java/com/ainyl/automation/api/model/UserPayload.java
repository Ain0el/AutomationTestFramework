package com.ainyl.automation.api.model;

import com.ainyl.automation.support.TestDataGenerator;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Request body untuk Create User dan Update User.
 * Field yang null tidak ikut dikirim (supaya bisa dipakai untuk test negatif).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserPayload(String firstName, String lastName, String email) {

    public static UserPayload random() {
        return new UserPayload("Automation", "Tester", TestDataGenerator.randomEmail());
    }

    public UserPayload withEmail(String newEmail) {
        return new UserPayload(firstName, lastName, newEmail);
    }

    public UserPayload without(String field) {
        return switch (field) {
            case "firstName" -> new UserPayload(null, lastName, email);
            case "lastName" -> new UserPayload(firstName, null, email);
            case "email" -> new UserPayload(firstName, lastName, null);
            default -> throw new IllegalArgumentException("Field tidak dikenal: " + field);
        };
    }
}
