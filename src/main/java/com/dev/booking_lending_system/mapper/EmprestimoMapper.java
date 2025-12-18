package com.dev.booking_lending_system.mapper;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.dev.booking_lending_system.dto.request.EmprestimoRequest;
import com.dev.booking_lending_system.dto.response.EmprestimoResponse;
import com.dev.booking_lending_system.model.Emprestimo;
import com.dev.booking_lending_system.model.Livro;
import com.dev.booking_lending_system.repository.LivroRepository;

@Component
public class EmprestimoMapper {

    LivroRepository livroRepository;

    public EmprestimoMapper(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public Emprestimo toEmprestimoModel (EmprestimoRequest emprestimoRequest, UUID id_livro){

        Emprestimo emprestimo = new Emprestimo();

        Livro livro = new Livro();
        livro = livroRepository.findById(id_livro).orElseThrow();

        emprestimo.setQuem_pegou(emprestimoRequest.quem_pegou());
        emprestimo.setPrevisao_devolucao(emprestimoRequest.previsao_devolucao());
        emprestimo.setLivro(livro);
        emprestimo.setData_retirada(LocalDate.now());

        return emprestimo;
    }

    public EmprestimoResponse toEmprestimoResponse(Emprestimo emprestimo){
        Livro livro = new Livro();
        livro = livroRepository.findById(emprestimo.getLivro().getId()).orElseThrow(()-> new RuntimeException("Livro não encontrado!"));
        return new EmprestimoResponse(
            emprestimo.getId_emprestimo(),
            emprestimo.getQuem_pegou(), 
            emprestimo.getData_retirada(), 
            emprestimo.getPrevisao_devolucao(), 
            livro.getTitulo());
    }

    public List <EmprestimoResponse> toListEmprestimoResponse(List<Emprestimo> emprestimos){
        return emprestimos.stream()
                          .map(this::toEmprestimoResponse)
                          .toList();
    }
    
}
