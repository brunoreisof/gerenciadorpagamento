package com.breis.gerenciadorpagamento.pagamento.domain.request;


import com.breis.gerenciadorpagamento.configuration.annotation.CpfCnpj;
import com.breis.gerenciadorpagamento.configuration.annotation.ValidEnum;
import com.breis.gerenciadorpagamento.pagamento.domain.enums.StatusProcessamento;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
public class FiltroPagamentoRequest {

    @Positive
    private Integer codigo;

    @CpfCnpj
    private String cpfCnpjPagador;

    @ValidEnum(enumClass = StatusProcessamento.class)
    private String status;

    public static FiltroPagamentoRequest instance() {
        return FiltroPagamentoRequest.builder()
                .codigo(1)
                .cpfCnpjPagador("12345678909")
                .status("PENDENTE_PROCESSAMENTO")
                .build();
    }
}
