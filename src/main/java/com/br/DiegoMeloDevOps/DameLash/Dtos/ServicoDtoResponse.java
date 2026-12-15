package com.br.DiegoMeloDevOps.DameLash.Dtos;


import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ServicoDtoResponse {

    private Long idServico;
    private String nomeServico;
    private BigDecimal valorServico;
    private Integer duracaoMinutos;

}
