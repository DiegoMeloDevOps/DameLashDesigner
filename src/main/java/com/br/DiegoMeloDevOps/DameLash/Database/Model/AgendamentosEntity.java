package com.br.DiegoMeloDevOps.DameLash.Database.Model;

import com.br.DiegoMeloDevOps.DameLash.Enums.TiposCilios;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

@Entity
public class AgendamentosEntity {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long idAgendamento;
    @NotNull
    private LocalDateTime dataAgendamento;
    @NotNull
    private Enum<TiposCilios> tipoAgendamento;

}
