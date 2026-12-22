package com.br.DiegoMeloDevOps.DameLash.Controller;

import com.br.DiegoMeloDevOps.DameLash.Database.Repository.AgendamentosRepository;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ServicoRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.AgendamentoDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.AgendamentoDtoResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import com.br.DiegoMeloDevOps.DameLash.Service.AgendamentosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Validated

@RestController
@RequestMapping("/v1/agendamentos")
public class AgendamentosController {

    private final AgendamentosService agendamentosService;

    // criar o agendamento
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgendamentoDtoResponse criarAgendamento (@RequestBody @Valid AgendamentoDtoRequest agendamentoDtoRequest) throws BadRequestException, NotFoundException{
        return agendamentosService.criarAgendamento(agendamentoDtoRequest);
    }

    // buscar por id o agendamento
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoDtoResponse buscarPorId(@PathVariable @Valid Long id) throws NotFoundException{
        return agendamentosService.buscarPorId(id);
    }

    // atualizar todos os campos do agendamento
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoDtoResponse atualizarAgendamento(@RequestBody @Valid AgendamentoDtoRequest agendamentoDtoRequest, @PathVariable Long id) throws NotFoundException{
        return agendamentosService.atualizarAgendamento(agendamentoDtoRequest, id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AgendamentoDtoResponse> listarAgendamento() throws NotFoundException{
        return agendamentosService.listarAgendamentos();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAgendamento(@PathVariable Long id) throws NotFoundException{
        agendamentosService.deletarAgendamento(id);
    }

    @PatchMapping("/{id}/cancelar")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoDtoResponse cancelarAgendamento(
            @PathVariable Long id) {

        return agendamentosService.cancelarAgendamento(id);
    }

    @PatchMapping("/{id}/confirmar")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoDtoResponse confirmarAgendamento(@PathVariable Long id) {

        return agendamentosService.confirmarAgendamento(id);
    }

    @PatchMapping("/{id}/concluir")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoDtoResponse concluirAgendamento(@PathVariable Long id) {

        return agendamentosService.concluirAgendamento(id);
    }









}
