package com.br.DiegoMeloDevOps.DameLash.Dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ServicoDtoRequest {

    @NotBlank(message = "O Campo Serviço não pode ficar Vazio!")
    private String nomeServico;
    @NotNull(message = "O Campo Valor Serviço não pode ficar Vazio!")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero!")
    private BigDecimal valorServico;
    @NotNull(message = "O Campo Duração Minutos não pode ficar Vazio!")
    @Min(value = 1, message = "A duração deve ser no minimo de 1 minuto!")
    private Integer duracaoMinutos;


}
