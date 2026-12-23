package com.todolist.demotodolist.exception;

public class TodoNotFoundException  extends RuntimeException {
     public TodoNotFoundException(String message){
         super(message);
     }
}
