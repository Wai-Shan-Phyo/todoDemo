package com.todolist.demotodolist.entity;

import com.todolist.demotodolist.enums.TodoPriority;
import com.todolist.demotodolist.enums.TodoStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false , length = 255)
  private String title;

  @Column(columnDefinition = "Text")
  private String description;

  @Enumerated(EnumType.STRING)
  private TodoStatus status;

  @Enumerated(EnumType.STRING)
  private TodoPriority priority;
  private LocalDate dueDate;

  private LocalDateTime createdAt;

  private LocalDateTime updatedUp;

  @PrePersist
  protected void onCreate(){
    createdAt = LocalDateTime.now();
    updatedUp=LocalDateTime.now();
  }
  @PreUpdate
  protected void onUpdate() {
    updatedUp = LocalDateTime.now();
  }
}
