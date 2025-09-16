package com.breis.gerenciadorpagamento.pagamento.domain.request;


import com.breis.gerenciadorpagamento.configuration.annotation.ValidEnum;
import com.breis.gerenciadorpagamento.pagamento.domain.enums.StatusProcessamento;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
public class ProcessarPagamentoRequest {

    @Hidden
    private Integer codigo;

    @NotBlank
    @ValidEnum(enumClass = StatusProcessamento.class)
    private String status;

    public static ProcessarPagamentoRequest instance() {
        return ProcessarPagamentoRequest.builder().status("PENDENTE_PROCESSAMENTO").build();
    }

}
