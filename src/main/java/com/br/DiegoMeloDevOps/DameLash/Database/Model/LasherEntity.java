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
@Table(name = "lasher")
public class LasherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLasher;
    @NotBlank
    private String nome;

    @OneToMany(mappedBy = "lasher")
    private List<AgendamentosEntity> agendamentosList = new ArrayList<>();

    @OneToMany(mappedBy = "lasher")
    private List<ClientesEntity> clientes;

}
