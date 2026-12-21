package com.br.DiegoMeloDevOps.DameLash.Database.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Builder

@Entity
@Table(name = "cliente")
public class ClientesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;
    @NotBlank
    private String nome;

    @NotBlank
    // o atributo é um email, é para verificar se  o campo segue o formato de endereço correto
    @Email(message = "Formato de email inválido")
    // evitar duplicidade de email
    @Column( nullable = false, unique = true)
    private String email;

    @NotBlank
    private String telefone;

    @OneToMany(mappedBy = "cliente")
    @JsonIgnore
    @Builder.Default
    private List<AgendamentosEntity> agendamentosList = new ArrayList<>();





}
