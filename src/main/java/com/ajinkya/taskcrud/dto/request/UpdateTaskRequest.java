package com.ajinkya.taskcrud.dto.request;

import com.ajinkya.taskcrud.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 120, message = "Title can have at most 120 characters")
        String title,

        @Size(max = 1000, message = "Description can have at most 1000 characters")
        String description,

        @NotNull(message = "Status is required")
        TaskStatus status
) {
}
