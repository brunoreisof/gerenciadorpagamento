package com.breis.gerenciadorpagamento.usuario.repository;


import com.breis.gerenciadorpagamento.usuario.domain.enums.TipoCargo;
import com.breis.gerenciadorpagamento.usuario.domain.model.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, Long> {

    Optional<Cargo> findByCargo(TipoCargo cargo);

}
