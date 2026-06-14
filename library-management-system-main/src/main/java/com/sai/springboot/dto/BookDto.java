package com.sai.springboot.dto;

import com.sai.springboot.entities.User;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {

    private Long id;

    @NotBlank(message = "Book title cannot be empty")
    private String title;

    @NotBlank(message = "Author name cannot be empty")
    private String author;

    private boolean borrowed;

    private User borrowedBy;
}