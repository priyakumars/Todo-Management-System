package com.example.HelloWorld.models;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NonNull;

@Entity
@Data
@JsonPropertyOrder({"id", "title", "description", "isCompleted"})
public class Todo {
    @Id
    @GeneratedValue
    Long id;
    @NonNull
    @NotBlank
    @Schema(name="title", example = "Complete Spring Boot")
    String title;
    @NonNull
    @NotBlank
    String description;
    Boolean isCompleted;
}
