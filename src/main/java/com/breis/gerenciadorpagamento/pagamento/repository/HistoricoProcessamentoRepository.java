package com.breis.gerenciadorpagamento.pagamento.repository;

import com.breis.gerenciadorpagamento.pagamento.domain.model.HistoricoProcessamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoricoProcessamentoRepository extends JpaRepository<HistoricoProcessamento, Integer> {

}
