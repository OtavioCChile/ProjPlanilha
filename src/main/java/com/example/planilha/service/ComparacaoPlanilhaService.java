package com.example.planilha.service;

import com.example.planilha.model.ComparacaoPlanilha;
import com.example.planilha.repository.ComparacaoPlanilhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComparacaoPlanilhaService {

    @Autowired
    private ComparacaoPlanilhaRepository comparacaoPlanilhaRepository;

    public ComparacaoPlanilha save(ComparacaoPlanilha comparacaoPlanilha){
        return comparacaoPlanilhaRepository.save(comparacaoPlanilha);
    }

    public List<ComparacaoPlanilha> findAll(){
        return comparacaoPlanilhaRepository.findAll();
    }
}
