package com.example.planilha.controllers;


import com.example.planilha.model.ComparacaoPlanilha;
import com.example.planilha.service.ComparacaoPlanilhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comparacaoPlanilha")
public class ComparacaoPlanilhaController {

    @Autowired
    private ComparacaoPlanilhaService comparacaoPlanilhaService;

    @PostMapping
    public ComparacaoPlanilha save(@RequestBody ComparacaoPlanilha comparacaoPlanilha){
        return comparacaoPlanilhaService.save(comparacaoPlanilha);
    }

    @GetMapping
    public List<ComparacaoPlanilha> findAll() {
        return comparacaoPlanilhaService.findAll();
    }

}
