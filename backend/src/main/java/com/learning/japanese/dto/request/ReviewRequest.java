package com.learning.japanese.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewRequest {

    @NotNull(message = "Vocabulary ID is required")
    private Long vocabularyId;

    @NotNull(message = "Quality rating is required")
    @Min(value = 1, message = "Quality must be between 1 and 5")
    @Max(value = 5, message = "Quality must be between 1 and 5")
    private Integer quality; // 1=Hard, 3=Medium, 5=Easy
}
