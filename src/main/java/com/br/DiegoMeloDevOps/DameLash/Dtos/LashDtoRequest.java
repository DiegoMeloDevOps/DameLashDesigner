package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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


public class LashDtoRequest {

    @NotBlank(message = "O campo Nome não pode ficar vazio!")
    private String nome;
    @NotBlank(message = "O campo Email não pode ficar vazio!")
    @Email
    private String email;
    @NotBlank(message = "O campo Telefone não pode ficar vazio!")
    private String telefone;
    @NotNull
    private List<Long> idServicos = new ArrayList<>();
    // aqui podemos deixar null pois , ao criar não sabemos seus agendamentos e nem seus clientes
    private List<AgendamentosEntity> agendamentos = new ArrayList<>();
    private List<ClientesEntity> clientes = new ArrayList<>();


}
