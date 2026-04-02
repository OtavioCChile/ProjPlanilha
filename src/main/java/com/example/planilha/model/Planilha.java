package com.example.planilha.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "planilhas")
@Data
public class Planilha {

    @Id
    private String id;
    private String NomePlanilha;
    private double TamanhoArquivo;
    private int QtdLinhas;
    private int QtdColunas;
    private Usuario UsuarioCadastro;
    private boolean Status;



}
