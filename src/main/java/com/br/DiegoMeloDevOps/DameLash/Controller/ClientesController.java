package com.br.DiegoMeloDevOps.DameLash.Controller;


import com.br.DiegoMeloDevOps.DameLash.Dtos.ClientesDtosRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ClientesDtosResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import com.br.DiegoMeloDevOps.DameLash.Service.ClientesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Validated

@RestController
@RequestMapping("/v1/clientes")
public class ClientesController {

    private final ClientesService clientesService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientesDtosResponse criarCliente(@Valid @RequestBody ClientesDtosRequest clientesDtosRequest) throws BadRequestException{
        return clientesService.criarCliente(clientesDtosRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ClientesDtosResponse> listarClientes(){
        return clientesService.ListarCliente();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClientesDtosResponse buscarClienteId(@Valid @PathVariable Long id) throws NotFoundException {
        return clientesService.buscarClienteId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientesDtosResponse atualizarCliente(@Valid @RequestBody ClientesDtosRequest clientesDtosRequest,@PathVariable Long id) throws NotFoundException{
        return clientesService.atualizarCliente(clientesDtosRequest,id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarClienteId(@PathVariable Long id) throws NotFoundException{
        clientesService.deletarClienteId(id);
    }


}
