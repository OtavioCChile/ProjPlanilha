package com.example.planilha.repository;

import com.example.planilha.model.HistoricoComparacaoPlanilhas;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoComparacaoPlanilhasRepository extends MongoRepository<HistoricoComparacaoPlanilhas,String> {
}
