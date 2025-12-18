package com.dev.booking_lending_system.dto.response;

import java.time.LocalDate;
import java.util.UUID;


public record EmprestimoResponse(
    UUID id_emprestimo,
    String quem_pegou,
    LocalDate data_retirada,
    LocalDate previsao_devolucao,
    String titulo
) {
  
} 