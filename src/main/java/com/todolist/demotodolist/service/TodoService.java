package com.todolist.demotodolist.service;

import com.todolist.demotodolist.dto.request.CreateTodoRequest;
import com.todolist.demotodolist.dto.request.UpdateTodoRequest;
import com.todolist.demotodolist.dto.response.TodoResponse;
import java.util.List;

public interface TodoService {
    TodoResponse createTodo(CreateTodoRequest request);
    List<TodoResponse> getAllTodos();
    TodoResponse getTodoById(Long id);
    TodoResponse updateTodo(Long id, UpdateTodoRequest request);
    void deleteTodo(Long id);
}
