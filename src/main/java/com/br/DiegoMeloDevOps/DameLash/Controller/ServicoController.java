package com.br.DiegoMeloDevOps.DameLash.Controller;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import com.br.DiegoMeloDevOps.DameLash.Service.ServicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/servicos")
@Validated
public class ServicoController {

    private final ServicoService servicoService;

    // criar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoEntity criarServico(@Valid @RequestBody ServicoDtoRequest servicoDtoRequest){
        return servicoService.criarServico(servicoDtoRequest);
    }

    // listar
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ServicoDtoResponse> listarServico(){
        return servicoService.listarServico();
    }
    // recebe do caminho/path a variavel para a busca do servico
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Optional<ServicoDtoResponse> buscarServicoId(@PathVariable Long id){
        return servicoService.buscaServicoId(id);
    }

    // deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarServicoId(@PathVariable Long id) throws NotFoundException{
        servicoService.deletarServicoId(id);
    }

    //atualizar
    @PutMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoDtoResponse atualizarServico(@Valid @RequestBody ServicoDtoResponse servicoDtoResponse) throws NotFoundException {
       return servicoService.atualizarServico(servicoDtoResponse);
    }
}
