package com.br.DiegoMeloDevOps.DameLash.Database.Model;
import jakarta.persistence.*;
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
    private String email;
    @NotBlank
    private String telefone;

    @OneToMany(mappedBy = "cliente")
    List<AgendamentosEntity> agendamentosList = new ArrayList<>() ;

    @ManyToOne
    @JoinColumn(name = "lasher_id")
    private LasherEntity lasher;




}
