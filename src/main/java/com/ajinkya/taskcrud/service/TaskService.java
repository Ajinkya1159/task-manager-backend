package com.ajinkya.taskcrud.service;

import com.ajinkya.taskcrud.dto.request.CreateTaskRequest;
import com.ajinkya.taskcrud.dto.request.UpdateTaskRequest;
import com.ajinkya.taskcrud.dto.response.PagedResponse;
import com.ajinkya.taskcrud.dto.response.TaskResponse;

public interface TaskService {

    PagedResponse<TaskResponse> findAll(int page, int size, String sortBy, String direction);

    TaskResponse findById(Long id);

    TaskResponse create(CreateTaskRequest request);

    TaskResponse update(Long id, UpdateTaskRequest request);

    void delete(Long id);
}
