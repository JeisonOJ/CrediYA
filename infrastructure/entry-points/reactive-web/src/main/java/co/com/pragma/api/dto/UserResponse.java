package co.com.pragma.api.dto;

import java.time.LocalDate;

public record UserResponse(
        String id,
        String name,
        String lastname,
        String email,
        LocalDate birthDate,
        String address,
        String phoneNumber,
        Integer baseSalary,
        LocalDate createdAt
) {
}
