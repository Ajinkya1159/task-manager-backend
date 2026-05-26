package com.ajinkya.taskcrud.mapper;

import com.ajinkya.taskcrud.dto.response.TaskResponse;
import com.ajinkya.taskcrud.model.Task;

public class TaskMapper {

    private TaskMapper() {
    }

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
