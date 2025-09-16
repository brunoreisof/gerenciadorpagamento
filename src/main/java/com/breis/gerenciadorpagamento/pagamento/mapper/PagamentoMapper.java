package com.breis.gerenciadorpagamento.pagamento.mapper;

import com.breis.gerenciadorpagamento.pagamento.domain.model.Pagamento;
import com.breis.gerenciadorpagamento.pagamento.domain.request.PagamentoRequest;
import com.breis.gerenciadorpagamento.pagamento.domain.response.PagamentoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PagamentoMapper {

    PagamentoMapper INSTANCE = Mappers.getMapper(PagamentoMapper.class);

    PagamentoResponse mapToResponse(Pagamento pagamento);

    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "excluido", ignore = true)
    Pagamento mapToEntity(PagamentoRequest dto);

    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataInsercao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "excluido", ignore = true)
    void updateFromDTO(@MappingTarget Pagamento pagamento, PagamentoRequest dto);
}