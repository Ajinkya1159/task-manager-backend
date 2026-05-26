package com.ajinkya.taskcrud.service.impl;

import com.ajinkya.taskcrud.dto.request.CreateTaskRequest;
import com.ajinkya.taskcrud.dto.request.UpdateTaskRequest;
import com.ajinkya.taskcrud.dto.response.PagedResponse;
import com.ajinkya.taskcrud.dto.response.TaskResponse;
import com.ajinkya.taskcrud.exception.BadRequestException;
import com.ajinkya.taskcrud.exception.ResourceNotFoundException;
import com.ajinkya.taskcrud.mapper.TaskMapper;
import com.ajinkya.taskcrud.model.Task;
import com.ajinkya.taskcrud.repository.TaskRepository;
import com.ajinkya.taskcrud.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class TaskServiceImpl implements TaskService {

    private static final int MAX_PAGE_SIZE = 100;
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "id",
            "title",
            "status",
            "createdAt",
            "updatedAt"
    );

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public PagedResponse<TaskResponse> findAll(int page, int size, String sortBy, String direction) {
        validatePagination(page, size);
        validateSortField(sortBy);

        Sort sort = Sort.by(getSortDirection(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<TaskResponse> taskPage = taskRepository.findAll(pageable)
                .map(TaskMapper::toResponse);

        return new PagedResponse<>(
                taskPage.getContent(),
                taskPage.getNumber(),
                taskPage.getSize(),
                taskPage.getTotalElements(),
                taskPage.getTotalPages(),
                taskPage.isFirst(),
                taskPage.isLast()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        return TaskMapper.toResponse(getTaskOrThrow(id));
    }

    @Override
    @Transactional
    public TaskResponse create(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());

        Task savedTask = taskRepository.save(task);
        return TaskMapper.toResponse(savedTask);
    }

    @Override
    @Transactional
    public TaskResponse update(Long id, UpdateTaskRequest request) {
        Task task = getTaskOrThrow(id);
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());

        return TaskMapper.toResponse(task);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Task task = getTaskOrThrow(id);
        taskRepository.delete(task);
    }

    private Task getTaskOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    private void validatePagination(int page, int size) {
        if (page < 0) {
            throw new BadRequestException("Page number cannot be negative");
        }

        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new BadRequestException("Page size must be between 1 and " + MAX_PAGE_SIZE);
        }
    }

    private void validateSortField(String sortBy) {
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new BadRequestException("Invalid sort field: " + sortBy);
        }
    }

    private Sort.Direction getSortDirection(String direction) {
        try {
            return Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException("Sort direction must be asc or desc");
        }
    }
}
