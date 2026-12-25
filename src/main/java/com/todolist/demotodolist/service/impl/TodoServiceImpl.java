package com.todolist.demotodolist.service.impl;

import com.todolist.demotodolist.dto.request.CreateTodoRequest;
import com.todolist.demotodolist.dto.request.UpdateTodoRequest;
import com.todolist.demotodolist.dto.response.TodoResponse;
import com.todolist.demotodolist.entity.Todo;
import com.todolist.demotodolist.enums.TodoStatus;
import com.todolist.demotodolist.exception.TodoNotFoundException;
import com.todolist.demotodolist.repository.TodoRepository;
import com.todolist.demotodolist.service.TodoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {
     private final TodoRepository repository;
     public TodoServiceImpl(TodoRepository repository){
         this.repository=repository;
     }

    @Override
    public TodoResponse createTodo(CreateTodoRequest request) {
         Todo todo = new Todo();
         todo.setTitle(request.getTitle());
         todo.setDescription(request.getDescription());
         todo.setPriority(request.getPriority());
         todo.setStatus(TodoStatus.PENDING);
         todo.setDueDate(request.getDueDate());
         Todo savedTodo = repository.save(todo);

         return mapToResponse(savedTodo);
    }

    @Override
    public List<TodoResponse> getAllTodos() {
        return repository.findAll()
                 .stream()
                 .map(this::mapToResponse)
                 .toList(); // TodoEntity တစ်ခုချင်းစီကို TodoResponse အဖြစ် ပြောင်း|ပြောင်းပြီးသား Data တွေကို List ပြန်လုပ်

    }

    @Override
    public TodoResponse getTodoById(Long id) {
         Todo todo = repository.findById(id)
                 .orElseThrow(() ->
                         new TodoNotFoundException(
                                 "Todo not found with ID: " + id
                         ));
        return mapToResponse(todo);
    }

    @Override
    public TodoResponse updateTodo(Long id, UpdateTodoRequest request) {
         Todo todo = repository.findById(id)
                 .orElseThrow(()->new TodoNotFoundException("Todo Not Found" + id));
         todo.setTitle(request.getTitle());
         todo.setPriority(request.getPriority());
         todo.setDescription(request.getDescription());
         todo.setStatus(request.getStatus());
         todo.setDueDate(request.getDueDate());
          Todo updatedTodo = repository.save(todo);
         return mapToResponse(updatedTodo);
    }

    @Override
    public void deleteTodo(Long id) {
             Todo todo = repository.findById(id)
                     .orElseThrow(()-> new TodoNotFoundException("Not Found" + id));
             repository.delete(todo);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TodoResponse> getAllTodos(Pageable page) {

        return repository.findAll(page).map(this::mapToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TodoResponse> getAllTodoByStats(TodoStatus status, Pageable page) {
        return repository.findByStatus(status,page).map(this::mapToResponse);
    }



    private TodoResponse mapToResponse(Todo todo){
        TodoResponse todoResponse = new TodoResponse();
        todoResponse.setId(todo.getId());
        todoResponse.setTitle(todo.getTitle());
        todoResponse.setDescription(todo.getDescription());
        todoResponse.setPriority(todo.getPriority());
        todoResponse.setStatus(todo.getStatus());
        todoResponse.setDueDate(todo.getDueDate());
        todoResponse.setCreatedAt(todo.getCreatedAt());
        todoResponse.setUpdatedAt(todo.getUpdatedAt());
        return  todoResponse;
    }
}
