package com.blackboxai.librarymanagement.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterMemberRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        String phone) {
}
