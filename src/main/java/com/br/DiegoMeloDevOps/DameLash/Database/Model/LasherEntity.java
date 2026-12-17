package com.br.DiegoMeloDevOps.DameLash.Database.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String telefone;


    @ElementCollection
    @CollectionTable(
            name = "lasher_servicos",
            joinColumns = @JoinColumn(name = "lasher_id")
    )
    @Column(name = "servico_id")
    @Builder.Default
    private List<Long> idServicos = new ArrayList<>();

    @OneToMany(mappedBy = "lasher")
    @JsonIgnore
    @Builder.Default
    private List<AgendamentosEntity> agendamentosList = new ArrayList<>();



}
