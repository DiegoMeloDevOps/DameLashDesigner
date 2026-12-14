package com.br.DiegoMeloDevOps.DameLash.Controller;


import com.br.DiegoMeloDevOps.DameLash.Service.ClientesService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Validated

@RestController
@RequestMapping("/v1/clientes")
public class ClientesController {

    private final ClientesService clientesService;


}
