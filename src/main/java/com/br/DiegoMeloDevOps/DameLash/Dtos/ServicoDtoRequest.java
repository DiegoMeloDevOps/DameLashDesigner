package com.br.DiegoMeloDevOps.DameLash.Dtos;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ServicoDtoRequest {

    private String nomeServico;
    private BigDecimal valorServico;


}
