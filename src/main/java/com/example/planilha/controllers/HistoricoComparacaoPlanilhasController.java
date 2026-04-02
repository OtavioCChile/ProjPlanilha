package com.example.planilha.controllers;


import com.example.planilha.model.HistoricoComparacaoPlanilhas;
import com.example.planilha.service.HistoricoComparacaoPlanilhasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historicoComparacaoPlanilhasService")
public class HistoricoComparacaoPlanilhasController {

    @Autowired
    private HistoricoComparacaoPlanilhasService historicoComparacaoPlanilhasService;

    @PostMapping
    public HistoricoComparacaoPlanilhas save(@RequestBody HistoricoComparacaoPlanilhas historicoComparacaoPlanilha){
        return historicoComparacaoPlanilhasService.save(historicoComparacaoPlanilha);
    }

    @GetMapping
    public List<HistoricoComparacaoPlanilhas> findAll(){
        return historicoComparacaoPlanilhasService.findAll();
    }
}
