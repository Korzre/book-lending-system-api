package com.dev.booking_lending_system.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.dev.booking_lending_system.dto.request.LivroRequest;
import com.dev.booking_lending_system.dto.response.LivroResponse;
import com.dev.booking_lending_system.model.*;
@Component
public class LivroMapper {
    
    public Livro toModel(LivroRequest livroRequest){
        Livro livro = new Livro();
        livro.setTitulo(livroRequest.titulo());
        livro.setAutor(livroRequest.autor());
        livro.setDono(livroRequest.dono());
        livro.setGenero(livroRequest.genero());
        livro.setStatus(livroRequest.status());
      
        return livro;
    }


    public LivroResponse toLivroResponse(Livro livro){
        return new LivroResponse(
            livro.getId(),
            livro.getTitulo(),
            livro.getAutor(),
            livro.getDono(),
            livro.getGenero(),
            livro.getStatus()
        );
    }

    public List<LivroResponse> tolivroResponses(List<Livro> livros){
        return livros.stream()
                     .map(this::toLivroResponse)
                     .toList();
    }
}
