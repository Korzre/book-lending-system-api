package com.dev.booking_lending_system.dto.response;

import java.util.UUID;

import com.dev.booking_lending_system.model.Status;

public record LivroResponse(
     UUID id,
     String titulo,
     String autor,
     String dono,
     String genero,
     Status status
) {
    
}
