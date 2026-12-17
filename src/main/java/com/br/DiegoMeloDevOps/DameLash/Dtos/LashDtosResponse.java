package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class LashDtosResponse {

    private Long idLasher;
    private String nome;
    private String email;
    private String telefone;
    private List<Long> idServicos = new ArrayList<>();
    // eles podem ter mais de 1 agendamento e mais de 1 cliente
    // ent retornamos uma lista do tipo ArrayList
    @Builder.Default
    private List<AgendamentosEntity> agendamentos = new ArrayList<>();
    @Builder.Default
    private List<ClientesEntity> clientes = new ArrayList<>();

}
