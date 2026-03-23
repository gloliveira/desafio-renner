package com.renner.desafio.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferenciaDTO {

    @NotNull(message = "ID da conta de origem é obrigatório")
    private Long idOrigem;

    @NotNull(message = "ID da conta de destino é obrigatório")
    private Long idDestino;

    @NotNull(message = "O valor da transferência é obrigatório")
    @Positive(message = "O valor da transferência deve ser maior que zero")
    private BigDecimal valor;
}
