package com.example.planilha.repository;

import com.example.planilha.model.ScoreComparacao;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScoreComparacaoRepository extends MongoRepository<ScoreComparacao,String> {
}
