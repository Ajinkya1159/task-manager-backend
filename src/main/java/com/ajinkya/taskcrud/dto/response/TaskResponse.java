package com.ajinkya.taskcrud.dto.response;

import com.ajinkya.taskcrud.model.TaskStatus;

import java.time.Instant;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}
