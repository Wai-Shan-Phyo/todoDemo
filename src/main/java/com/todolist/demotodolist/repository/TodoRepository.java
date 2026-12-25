package com.todolist.demotodolist.repository;

import com.todolist.demotodolist.entity.Todo;
import com.todolist.demotodolist.enums.TodoPriority;
import com.todolist.demotodolist.enums.TodoStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo,Long> {
    List<Todo> findByTitle(String title);
    List<Todo> findByPriority(TodoPriority priority);
    List<Todo> findByStatusAndPriority(TodoStatus status,TodoPriority priority);
    List<Todo> findByTitleContainingIgnoreCase(String keyword);
    Page<Todo> findByStatus(TodoStatus status, Pageable pageable);
}
