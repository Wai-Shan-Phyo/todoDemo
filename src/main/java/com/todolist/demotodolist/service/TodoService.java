package com.todolist.demotodolist.service;

import com.todolist.demotodolist.dto.request.CreateTodoRequest;
import com.todolist.demotodolist.dto.request.UpdateTodoRequest;
import com.todolist.demotodolist.dto.response.TodoResponse;
import com.todolist.demotodolist.entity.Todo;
import com.todolist.demotodolist.enums.TodoStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TodoService {
    TodoResponse createTodo(CreateTodoRequest request);
    List<TodoResponse> getAllTodos();
    TodoResponse getTodoById(Long id);
    TodoResponse updateTodo(Long id, UpdateTodoRequest request);
    void deleteTodo(Long id);
    Page<TodoResponse> getAllTodos(Pageable page);
    Page<TodoResponse> getAllTodoByStats(TodoStatus status,Pageable page);
}
