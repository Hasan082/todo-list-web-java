package com.hasan.todo.dto;

import com.hasan.todo.model.Priority;
import com.hasan.todo.model.TodoStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record TodoForm(
        @NotBlank(message = "Title is required")
        @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters.")
        String title,

        @Size(max = 1000, message = "Description must not exceeded 1000 characters")
        String description,

        @NotNull(message = "Priority is required")
        Priority priority,

        @NotNull(message = "Status is required")
        TodoStatus status,

        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate dueDate
) {
    public TodoForm{
        title = (title == null) ? null : title.strip();
        description = (description == null) ? null : description.strip();
    }

}
