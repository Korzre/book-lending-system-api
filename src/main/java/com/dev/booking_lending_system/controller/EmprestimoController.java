package com.dev.booking_lending_system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.booking_lending_system.dto.request.EmprestimoRequest;
import com.dev.booking_lending_system.dto.response.EmprestimoResponse;
import com.dev.booking_lending_system.service.EmprestimoService;

@RestController
@RequestMapping("/api/livros/")
public class EmprestimoController {

    private EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService){
        this.emprestimoService = emprestimoService;
    }
    
    @PostMapping("{id}/emprestimos")
    public ResponseEntity<EmprestimoRequest> saveLending(@PathVariable UUID id, @RequestBody EmprestimoRequest emprestimoRequest){
        emprestimoService.saveEmprestimo(emprestimoRequest, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(emprestimoRequest);
    }

    @GetMapping("/emprestimos")
    public ResponseEntity<List<EmprestimoResponse>> toListEmprestimoResponses(){
        return ResponseEntity.ok(emprestimoService.toListEmprestimoResponses());
    }

    @PutMapping("emprestimos/{id}/devolver")
    public ResponseEntity<?> devolverBook(@PathVariable UUID id){
        Map<String, String> mensagem = new HashMap<>();
        mensagem.put("Message",emprestimoService.titulo_livro(id)+" devolvido com sucesso!");
        emprestimoService.devolverBook(id);
        return ResponseEntity.ok(mensagem);
    }
}
