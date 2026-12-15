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


public class ClientesDtosRequest {

    @NotNull(message = "O campo Nome não pode ficar vazio!")
    private String nome;
    @NotNull(message = "O campo Email não pode ficar vazio!")
    private String email;
    @NotNull(message = "O campo Telefone não pode ficar vazio!")
    private String telefone;
    private AgendamentosEntity agendamentos;


}


