package com.br.DiegoMeloDevOps.DameLash.Dtos;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ServicoDtoRequest {

    @NotNull(message = "O Campo Serviço não pode ficar Vazio!")
    private String nomeServico;
    @NotNull(message = "O Campo Valor Serviço não pode ficar Vazio!")
    private BigDecimal valorServico;
    @NotNull(message = "O Campo Duração Minutos não pode ficar Vazio!")
    private Integer duracaoMinutos;


}
