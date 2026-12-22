package com.br.DiegoMeloDevOps.DameLash.Database.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder


@Entity
@Table(name = "servico")
public class ServicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idServico;

    @NotBlank(message = "O campo nome não pode ficar vazio!")
    private String nomeServico;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal valorServico;

    @NotNull
    @Min(1)
    private Integer duracaoMinutos;

    @OneToMany(mappedBy = "servico")
    @JsonIgnore
    @Builder.Default
    private List<LasherEntity> lashers = new ArrayList<>();

    @OneToMany(mappedBy = "servico")
    @JsonIgnore
    @Builder.Default
    private List<AgendamentosEntity> agendamentosList = new ArrayList<>();


}
