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
    @Email(message = "Formato de Email Inválido!")
    // evitar duplicidade de email, impedir colunas com o mesmo valor de email
    @Column( nullable = false, unique = true)
    private String email;
    @NotBlank
    private String telefone;


    @ManyToOne(optional = false)
    @JoinColumn(name = "servico_id", nullable = false)
    private ServicoEntity servico;

    @OneToMany(mappedBy = "lasher")
    @JsonIgnore
    @Builder.Default
    private List<AgendamentosEntity> agendamentosList = new ArrayList<>();



}
