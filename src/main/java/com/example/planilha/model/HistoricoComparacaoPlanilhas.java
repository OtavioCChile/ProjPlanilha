package com.example.planilha.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "historicoComparacaoPlanilhas")
public class HistoricoComparacaoPlanilhas {

    @Id
    private String id;
    private ComparacaoPlanilha ComparacaoPlanilha;
    private String Data;

}
