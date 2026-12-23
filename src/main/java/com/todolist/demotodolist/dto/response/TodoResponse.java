package com.todolist.demotodolist.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.todolist.demotodolist.enums.TodoPriority;
import com.todolist.demotodolist.enums.TodoStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@JsonPropertyOrder({
        "id",
        "title",
        "description",
        "status",
        "priority",
        "dueDate",
        "createdAt",
        "updatedAt"
})
public class TodoResponse {
    private Long id;

    private String title;

    private String description;

    private TodoStatus status;

    private TodoPriority priority;

    private LocalDate dueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
