package com.example.planilha.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "scoreComparacao")
public class ScoreComparacao {

    @Id
    private String id;
    private String Descricao;
    private int Score;

}
