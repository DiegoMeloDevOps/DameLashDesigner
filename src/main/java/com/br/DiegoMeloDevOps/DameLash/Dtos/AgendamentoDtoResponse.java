package com.br.DiegoMeloDevOps.DameLash.Dtos;


import com.br.DiegoMeloDevOps.DameLash.Enums.StatusServico;


import lombok.*;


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
    private Enum<StatusServico> tipoAgendamento;

}
