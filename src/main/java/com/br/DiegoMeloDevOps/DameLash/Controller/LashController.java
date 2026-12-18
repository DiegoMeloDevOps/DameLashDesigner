package com.br.DiegoMeloDevOps.DameLash.Controller;

import com.br.DiegoMeloDevOps.DameLash.Database.Repository.LasherRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtosResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import com.br.DiegoMeloDevOps.DameLash.Service.LasherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Validated

@RestController
@RequestMapping("/v1/lasher")
public class LashController {

    private final LasherService lasherService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LashDtosResponse criarLash(@RequestBody @Valid LashDtoRequest lashDtoRequest){
        return lasherService.criarLash(lashDtoRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<LashDtosResponse> listarLashes(){
        return lasherService.listarLasher();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public LashDtosResponse atualizarLash(@RequestBody @Valid LashDtoRequest lashDtoRequest, @PathVariable Long id)throws NotFoundException{
        return lasherService.atualizarLasher(lashDtoRequest,id);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public LashDtosResponse buscarIdLash(@PathVariable Long id)throws NotFoundException{
        return lasherService.buscarLashId(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarLash(@PathVariable Long id){
        lasherService.deletarLash(id);
    }

}
