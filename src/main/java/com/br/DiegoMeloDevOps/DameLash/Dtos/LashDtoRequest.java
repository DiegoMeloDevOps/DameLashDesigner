package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class LashDtoRequest {

    @NotNull(message = "O id da lasher não pode ficar vazio!")
    private Long idLasher;
    @NotNull(message = "O campo nome não pode ficar vazio!")
    private String nome;
    private AgendamentosEntity agendamentos;

}
