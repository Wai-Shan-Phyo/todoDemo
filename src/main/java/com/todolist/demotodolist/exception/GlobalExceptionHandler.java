package com.todolist.demotodolist.exception;

import com.todolist.demotodolist.dto.response.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice //Controller တွေမှာ ဖြစ်လာတဲ့ Exception တွေကို Centralized နည်းနဲ့ Handle လုပ်
public class GlobalExceptionHandler {
      @ExceptionHandler(TodoNotFoundException.class) //Annotation က TodoNotFoundException ဖြစ်လာရင် ဒီ Method ကို အသုံးပြု
      public ResponseEntity<ErrorResponse> handleTodoNotFound(TodoNotFoundException ex, HttpServletRequest request){
           ErrorResponse response = new ErrorResponse(
                   LocalDateTime.now(),
                   HttpStatus.NOT_FOUND.value(),
                   HttpStatus.NOT_FOUND.getReasonPhrase(),
                   ex.getMessage(),
                   request.getServletPath()
           );
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
