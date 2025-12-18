package com.dev.booking_lending_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.booking_lending_system.model.Livro;
import com.dev.booking_lending_system.model.Status;

public interface LivroRepository extends JpaRepository <Livro, UUID>{
    List <Livro> findAllByStatus(Status status);
}
