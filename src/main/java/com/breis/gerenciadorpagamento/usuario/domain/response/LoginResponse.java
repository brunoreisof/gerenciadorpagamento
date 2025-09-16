package com.breis.gerenciadorpagamento.usuario.domain.response;

public record LoginResponse(
        String token,
        String refreshToken
) {
}