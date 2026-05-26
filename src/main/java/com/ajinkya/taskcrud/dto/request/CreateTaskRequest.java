package com.ajinkya.taskcrud.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTaskRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 120, message = "Title can have at most 120 characters")
        String title,

        @Size(max = 1000, message = "Description can have at most 1000 characters")
        String description
){}