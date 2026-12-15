package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;


import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class ClientesDtosResponse {

    private Long idCliente;
    private String nome;
    private String email;
    private String telefone;
    private AgendamentosEntity agendamentos;



}
