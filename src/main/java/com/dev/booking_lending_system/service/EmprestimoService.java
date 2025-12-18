package com.dev.booking_lending_system.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.dev.booking_lending_system.dto.request.EmprestimoRequest;
import com.dev.booking_lending_system.dto.response.EmprestimoResponse;
import com.dev.booking_lending_system.mapper.EmprestimoMapper;
import com.dev.booking_lending_system.repository.EmprestimoRepository;
import com.dev.booking_lending_system.repository.LivroRepository;
import com.dev.booking_lending_system.model.Emprestimo;
import com.dev.booking_lending_system.model.Livro;
import com.dev.booking_lending_system.model.Status;
@Service
public class EmprestimoService {
    private EmprestimoRepository emprestimoRepository;
    private EmprestimoMapper emprestimoMapper;
    private LivroRepository livroRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository, EmprestimoMapper emprestimoMapper, LivroRepository livroRepository){
        this.emprestimoRepository = emprestimoRepository;
        this.emprestimoMapper =emprestimoMapper;
        this.livroRepository = livroRepository;
    }

    public void saveEmprestimo(EmprestimoRequest emprestimoRequest, UUID id_livro){
        Emprestimo emprestimo = new Emprestimo();
        Livro livro = livroRepository.findById(id_livro).orElseThrow(()->(new RuntimeException("Livro não encontrado!")));
        emprestimo=emprestimoMapper.toEmprestimoModel(emprestimoRequest, id_livro);
        emprestimoRepository.save(emprestimo);
        livro.setStatus(Status.INDISPONIVEL);
        livroRepository.save(livro);

    }

    public List<EmprestimoResponse> toListEmprestimoResponses(){
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        return emprestimoMapper.toListEmprestimoResponse(emprestimos);
    }

    public void devolverBook(UUID id_livro){
        Emprestimo emprestimo = new Emprestimo();

        Livro livro = new Livro();
        livro = livroRepository.findById(id_livro).orElseThrow();
        emprestimo = emprestimoRepository.findByLivro(livro).stream().findFirst().orElseThrow();

        livro.setStatus(Status.DISPONIVEL);
        emprestimoRepository.delete(emprestimo);
        
        
    }

    public String titulo_livro(UUID id){
        Livro livro = new Livro();
        livro = livroRepository.findById(id).stream().findFirst().orElseThrow();

        return livro.getTitulo();
    }
}
