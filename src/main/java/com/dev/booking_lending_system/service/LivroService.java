package com.dev.booking_lending_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dev.booking_lending_system.dto.request.LivroRequest;
import com.dev.booking_lending_system.dto.response.LivroResponse;
import com.dev.booking_lending_system.mapper.LivroMapper;
import com.dev.booking_lending_system.model.Livro;
import com.dev.booking_lending_system.model.Status;
import com.dev.booking_lending_system.repository.LivroRepository;

@Service
public class LivroService {
    
    private LivroRepository livroRepository;
    private LivroMapper livroMapper;

    public LivroService(LivroRepository livroRepository, LivroMapper livroMapper){
        this.livroRepository = livroRepository;
        this.livroMapper = livroMapper;
    }

    public void saveBook(LivroRequest livroRequest){
        livroRepository.save(livroMapper.toModel(livroRequest));
    }

    public List <LivroResponse> listLivroResponses(){
        List<Livro> livro = livroRepository.findAll();
        return livroMapper.tolivroResponses(livro);
    }

      public List <LivroResponse> listLivrosDisponiveis(Status status){
        List<Livro> livro = livroRepository.findAllByStatus(status);
        return livroMapper.tolivroResponses(livro);
    }


}
