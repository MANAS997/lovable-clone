package com.example.lovable_clone.dto.project;

import java.time.Instant;

public record ProjectSummaryResponse(Long id,
                                     String ProjectName,
                                     Instant createdAt,
                                     Instant updatedAt) {
}
