package com.example.planilha.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "comparacaoPlanilha")
public class ComparacaoPlanilha {

    @Id
    private String id;
    private Planilha PlanilhaInicial;
    private Planilha PlanilhaComparacao;
    private String Descricao;
    private boolean Status;
    private ScoreComparacao ScoreComparacao;
    private String Data;

}
