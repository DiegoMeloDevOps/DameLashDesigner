package com.br.DiegoMeloDevOps.DameLash.Controller;

import com.br.DiegoMeloDevOps.DameLash.Database.Repository.LasherRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtosResponse;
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

}
