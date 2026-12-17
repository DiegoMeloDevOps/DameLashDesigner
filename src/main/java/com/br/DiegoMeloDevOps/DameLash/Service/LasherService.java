package com.br.DiegoMeloDevOps.DameLash.Service;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.LasherRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtosResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor

@Service
public class LasherService {

    private final LasherRepository lasherRepository;

    public LashDtosResponse criarLash(LashDtoRequest lashDtoRequest){

      LasherEntity lasher = LasherEntity.builder()
                .nome(lashDtoRequest.getNome())
              .telefone(lashDtoRequest.getTelefone())
              .email(lashDtoRequest.getEmail())
              .idServicos(lashDtoRequest.getIdServicos())
                .agendamentosList(lashDtoRequest.getAgendamentos())
                .build();

        lasherRepository.save(lasher);

        return LashDtosResponse.builder()
                .idLasher(lasher.getIdLasher())
                .nome(lasher.getNome())
                .telefone(lasher.getTelefone())
                .email(lasher.getEmail())
                .idServicos(lasher.getIdServicos())
                .agendamentos(lasher.getAgendamentosList())
                .build();

    }

    public List<LashDtosResponse> listarLasher(){

        // o metodo findall() retorna umma lista do tipo entity
        List<LasherEntity> lasherEntityList = lasherRepository.findAll();
        // atraves do stream, map e toList transformamos em uma lista do tipo dtoResponse
        return lasherEntityList.stream().map(lasherEntity -> LashDtosResponse.builder()
                .idLasher(lasherEntity.getIdLasher())
                .nome(lasherEntity.getNome())
                .telefone(lasherEntity.getTelefone())
                .email(lasherEntity.getEmail())
                .idServicos(lasherEntity.getIdServicos())
                .agendamentos(lasherEntity.getAgendamentosList())
                .clientes(
                        lasherEntity.getAgendamentosList().stream().map(AgendamentosEntity::getCliente)
                                .filter(Objects::nonNull)
                                .distinct()
                                .toList()
                )
                .build())
                .toList();



    }

}
