package com.br.DiegoMeloDevOps.DameLash.Database.Model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

@Entity
public class LasherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLasher;
    @NotBlank
    private String nome;
    @NotNull
    private AgendamentosEntity agendamentos;

}
