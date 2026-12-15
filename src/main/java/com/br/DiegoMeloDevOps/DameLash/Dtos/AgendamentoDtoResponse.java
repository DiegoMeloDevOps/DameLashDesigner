package com.br.DiegoMeloDevOps.DameLash.Dtos;


import com.br.DiegoMeloDevOps.DameLash.Enums.StatusAgendamento;


import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString

public class AgendamentoDtoResponse {

    private Long idAgendamento;

    private LocalDateTime dataAgendamento;

    private String nomeServico;

    private BigDecimal valorServico;

    private Integer duracaoMinutos;

    private StatusAgendamento statusAgendamento;

    private Long idCliente;

    private Long idLasher;

    private Long idServico;

}
