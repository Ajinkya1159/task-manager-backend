package com.ajinkya.taskcrud.repository;

import com.ajinkya.taskcrud.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
