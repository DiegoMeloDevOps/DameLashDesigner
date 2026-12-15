package com.br.DiegoMeloDevOps.DameLash.Dtos;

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

    @NotNull(message = "O Campo Data não pode ficar vazio!")
    private LocalDateTime dataAgendamento;

    @NotNull(message = "O Campo IdCliente não pode ficar vazio!")
    private Long idCliente;

    @NotNull(message = "O Campo IdLasherh não pode ficar vazio!")
    private Long idLasher;

    @NotNull(message = "O Campo IdServiço não pode ficar vazio!")
    private Long idServico;

}
