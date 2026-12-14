package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class ClientesDtosRequest {


    private String nome;
    private String email;
    private String telefone;
    private AgendamentosEntity agendamentos;

}


