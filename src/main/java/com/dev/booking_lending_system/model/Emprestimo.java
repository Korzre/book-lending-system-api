package com.dev.booking_lending_system.model;

import java.time.LocalDate;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Emprestimo {
    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id_emprestimo;
    private String quem_pegou;

    @CreatedDate
    private LocalDate data_retirada;

    private LocalDate previsao_devolucao;

    @ManyToOne
    @JoinColumn(name = "id_livro")
    private Livro livro;

}
