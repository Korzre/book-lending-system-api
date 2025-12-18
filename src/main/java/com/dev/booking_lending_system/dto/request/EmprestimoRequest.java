package com.dev.booking_lending_system.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record EmprestimoRequest(
    @NotBlank
    String quem_pegou,

    @NotBlank
    LocalDate previsao_devolucao
) {
} 
