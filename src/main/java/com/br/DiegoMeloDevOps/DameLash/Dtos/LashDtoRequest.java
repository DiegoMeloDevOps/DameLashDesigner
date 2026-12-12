package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class LashDtoRequest {


    private Long idLasher;
    private String nome;
    private AgendamentosEntity agendamentos;

}
