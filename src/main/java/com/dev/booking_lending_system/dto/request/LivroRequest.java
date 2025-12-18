package com.dev.booking_lending_system.dto.request;

import com.dev.booking_lending_system.model.Status;

import jakarta.validation.constraints.NotBlank;

public record LivroRequest(
     @NotBlank
     String titulo,

     @NotBlank
     String autor,

     @NotBlank
     String dono,

     @NotBlank
     String genero,

     Status status
) {
    
}
