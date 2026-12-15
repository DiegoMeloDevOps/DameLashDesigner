package com.br.DiegoMeloDevOps.DameLash.Database.Model;

import com.br.DiegoMeloDevOps.DameLash.Enums.StatusAgendamento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder


@Entity
@Table(name = "agendamento")
public class AgendamentosEntity {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long idAgendamento;

    @NotNull
    private LocalDateTime dataAgendamento;

    @NotNull
    private String nomeServico;

    @NotNull
    private BigDecimal valorServico;

    @Enumerated(EnumType.STRING)
    private StatusAgendamento statusAgendamento;

    @NotNull
    private Integer duracaoMinutos;



    @ManyToOne
    @JoinColumn( name = "cliente_id")
    private ClientesEntity cliente;

    @ManyToOne
    @JoinColumn( name = "lasher_id")
    private  LasherEntity lasher;

    @ManyToOne
    @JoinColumn(name = "servico_id")
    private ServicoEntity servico;
}
