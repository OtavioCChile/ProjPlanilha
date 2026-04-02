package com.example.planilha.controllers;


import com.example.planilha.model.Planilha;
import com.example.planilha.service.PlanilhaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planilha")
public class PlanilhaController {

    @Autowired
    private PlanilhaService planilhaService;

        @PostMapping
        public Planilha save(@RequestBody Planilha planilha){
            return planilhaService.save(planilha);
        }

        @GetMapping
        public List<Planilha> findAll(){
            return planilhaService.findAll();
        }
}
