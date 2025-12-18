package com.dev.booking_lending_system.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dev.booking_lending_system.dto.request.LivroRequest;
import com.dev.booking_lending_system.dto.response.LivroResponse;
import com.dev.booking_lending_system.model.Status;
import com.dev.booking_lending_system.service.LivroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/livros")
public class LivroController {
    
    private LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @PostMapping("")
    public ResponseEntity<LivroRequest> saveBook(@RequestBody @Valid LivroRequest livroRequest){
        livroService.saveBook(livroRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(livroRequest);
    }

    @GetMapping("")
    public ResponseEntity<List<LivroResponse>> listAllBooks(){
        return ResponseEntity.ok(livroService.listLivroResponses());
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<LivroResponse>> pegarDisponivel(@RequestParam Status status){
        return ResponseEntity.ok(livroService.listLivrosDisponiveis(status));
    }




    
}