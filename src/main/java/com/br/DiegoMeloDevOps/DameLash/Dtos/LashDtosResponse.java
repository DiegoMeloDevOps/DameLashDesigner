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
    private Long idServico;
    @Builder.Default
    private List<AgendamentosEntity> agendamentos = new ArrayList<>();
    @Builder.Default
    private List<ClientesEntity> clientes = new ArrayList<>();

}
