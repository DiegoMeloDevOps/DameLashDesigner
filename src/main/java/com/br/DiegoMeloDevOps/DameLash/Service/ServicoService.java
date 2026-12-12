package com.br.DiegoMeloDevOps.DameLash.Service;


import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoResponse;
import com.br.DiegoMeloDevOps.DameLash.Repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor

@Service
public class ServicoService {

    //injeção de depêndencias para usar metodos do repository
    private final ServicoRepository servicoRepository;

    // o metodo save precisa de uma entity , entao iremos retornar para o banco de dados a entity
    // porem com os valores do servicoRequest
    public ServicoEntity criarServico(ServicoDtoRequest servicoDtoRequest){

        // salvando no banco
        return servicoRepository.save(ServicoEntity.builder()
                        .nomeServico(servicoDtoRequest.getNomeServico())
                        .valorServico(servicoDtoRequest.getValorServico())
                .build());

    }

    // retorna uma lista do tipo Servico entity,
    // nao podemos retornar nossa entity para que o usuario nao interaja diretamente com a tabela
    public List<ServicoDtoResponse> listarServico(){

        // O repository retorna uma lista do tipo ServicoEntity, e precisamos transformar os valores desta lista
        // para uma lista do tipo ServiceDtoResponse
       return servicoRepository.findAll().stream().map(servicoEntity -> ServicoDtoResponse.builder()
               .idServico(servicoEntity.getIdServico())
               .nomeServico(servicoEntity.getNomeServico())
               .valorServico(servicoEntity.getValorServico())
               .build())
               .toList();

    }

    public Optional<ServicoDtoResponse> buscaServicoId(Long id){

        if (!servicoRepository.existsById(id)){
            throw new RuntimeException("Id não encontrado");
        }
        // fazendo a mudança de entity para ServiceDtoResponse atraves do map
        return servicoRepository.findById(id).map(servicoEntity -> ServicoDtoResponse.builder()
                .idServico(servicoEntity.getIdServico())
                .nomeServico(servicoEntity.getNomeServico())
                .valorServico(servicoEntity.getValorServico())
                .build());
    }





}
