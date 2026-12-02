package org.carpooling.platform.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import org.carpooling.platform.enums.UserRole;

public record UserRequestDTO(
        @NotNull
        String lastName,
        @NotNull
        String firstName,
        @NotNull
        String phone,
        @NotNull
        String email,
        @NotNull
        String password,
        @NotNull
        UserRole role,
        String licenseNumber
) {}
