package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Enums.StatusServico;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class AgendamentoDtoRequest {

    @NotNull
    private LocalDateTime dataAgendamento;
    @NotNull
    private Enum<StatusServico> tipoAgendamento;

}
