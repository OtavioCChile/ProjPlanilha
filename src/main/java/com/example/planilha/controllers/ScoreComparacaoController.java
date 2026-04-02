package com.example.planilha.controllers;

import com.example.planilha.model.ScoreComparacao;
import com.example.planilha.service.ScoreComparacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scoreComparacao")
public class ScoreComparacaoController {

    @Autowired
    private ScoreComparacaoService scoreComparacaoService;

        @PostMapping
        public ScoreComparacao save(@RequestBody ScoreComparacao scoreComparacao) {
            return scoreComparacaoService.save(scoreComparacao);
        }

        @GetMapping
        public List<ScoreComparacao> findAll() {
                return scoreComparacaoService.findAll();
        }
}
