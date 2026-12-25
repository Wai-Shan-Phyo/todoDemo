package com.todolist.demotodolist.controller;

import com.todolist.demotodolist.dto.request.CreateTodoRequest;
import com.todolist.demotodolist.dto.request.UpdateTodoRequest;
import com.todolist.demotodolist.dto.response.TodoResponse;
import com.todolist.demotodolist.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")
public class TodoController {
  private final TodoService todoService;
  public TodoController(TodoService todoService){
      this.todoService=todoService;
  }

  @PostMapping
  public ResponseEntity<TodoResponse> createTodo
          (@Valid @RequestBody CreateTodoRequest request){

      TodoResponse response = todoService.createTodo(request);
      return ResponseEntity
              .status(HttpStatus.CREATED)
              .body(response);
  }

//  @GetMapping
//  public ResponseEntity<List<TodoResponse>> getAllTodos(){
//      List<TodoResponse> responses = todoService.getAllTodos();
//      return ResponseEntity.ok(responses);
//  }

    @GetMapping
    public ResponseEntity<Page<TodoResponse>> getAllTodos(@PageableDefault(size = 10,sort="id",direction = Sort.Direction.DESC)Pageable page){
    Page<TodoResponse> todos = todoService.getAllTodos(page);
    return  ResponseEntity.ok(todos);
    }
  @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getById(@PathVariable Long id){
      TodoResponse response= todoService.getTodoById(id);
      return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo(@PathVariable Long id, @Valid @RequestBody UpdateTodoRequest request){
      TodoResponse todo = todoService.updateTodo(id,request);
      return ResponseEntity.ok(todo);

  }

  @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
      todoService.deleteTodo(id);
      return  ResponseEntity.noContent().build();
 }

}
