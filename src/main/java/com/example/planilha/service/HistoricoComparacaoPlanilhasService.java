package com.example.planilha.service;


import com.example.planilha.model.HistoricoComparacaoPlanilhas;
import com.example.planilha.repository.HistoricoComparacaoPlanilhasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoricoComparacaoPlanilhasService {

    @Autowired
    private HistoricoComparacaoPlanilhasRepository historicoComparacaoPlanilhasRepository;

    public HistoricoComparacaoPlanilhas save(HistoricoComparacaoPlanilhas historicoComparacaoPlanilha){
        return historicoComparacaoPlanilhasRepository.save(historicoComparacaoPlanilha);
    }

    public List<HistoricoComparacaoPlanilhas> findAll(){
        return historicoComparacaoPlanilhasRepository.findAll();
    }
}
