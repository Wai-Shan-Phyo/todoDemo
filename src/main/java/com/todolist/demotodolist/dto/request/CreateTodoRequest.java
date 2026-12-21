package com.todolist.demotodolist.dto.request;

import com.todolist.demotodolist.enums.TodoPriority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class CreateTodoRequest {
    @NotBlank(message = "Title is required")
    @Size(max = 255,message = "Title can't exceed length 255")
    private String title;

    private String description;

    @NotNull(message = "Priority is required")
    private TodoPriority priority;

    @FutureOrPresent(message = "DueDate must be today or in the future")
    private LocalDate dueDate;

    public @NotBlank(message = "Title is required") @Size(max = 255, message = "Title can't exceed length 255") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Title is required") @Size(max = 255, message = "Title can't exceed length 255") String title) {
        this.title = title;
    }


}
