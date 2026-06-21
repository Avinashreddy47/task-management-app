package com.taskapp.repository;

import com.taskapp.entity.Task;
import com.taskapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(User user);
    List<Task> findByUserAndStatus(User user, Task.TaskStatus status);
    List<Task> findByUserAndCategory(User user, Long categoryId);
    Optional<Task> findByIdAndUser(Long id, User user);
}
