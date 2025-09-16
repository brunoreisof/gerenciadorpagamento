package com.breis.gerenciadorpagamento.usuario.domain.response;


import com.breis.gerenciadorpagamento.usuario.domain.model.Cargo;

import java.util.List;

public record CreateUserResponse(
        String email,
        List<Cargo> cargos
) {
}