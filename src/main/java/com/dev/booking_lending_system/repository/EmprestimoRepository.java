package com.dev.booking_lending_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.booking_lending_system.model.Emprestimo;
import com.dev.booking_lending_system.model.Livro;

public interface EmprestimoRepository extends JpaRepository <Emprestimo, UUID>{
    List <Emprestimo> findByLivro(Livro livro);
}
