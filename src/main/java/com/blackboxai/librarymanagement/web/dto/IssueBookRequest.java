package com.blackboxai.librarymanagement.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record IssueBookRequest(
        @NotNull Long bookId,
        @NotNull Long memberId,
        @Min(1) int dueDays) {
}
