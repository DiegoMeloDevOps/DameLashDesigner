package com.br.DiegoMeloDevOps.DameLash.Dtos;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString


public class ClientesDtosRequest {

    @NotBlank(message = "O campo Nome não pode ficar vazio!")
    private String nome;

    @Email(message = "Formato de Email Inválido!")
    @Column(nullable = false , unique = true)
    @NotNull(message = "O campo Email não pode ficar vazio!")
    private String email;

    @NotBlank(message = "O campo Telefone não pode ficar vazio!")
    private String telefone;
    private AgendamentosEntity agendamentos;


}


