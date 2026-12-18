package com.br.DiegoMeloDevOps.DameLash.Service;


import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.ServicoDtoResponse;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ServicoRepository;
import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import jakarta.transaction.Transactional;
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
    @Transactional
    public ServicoEntity criarServico(ServicoDtoRequest servicoDtoRequest) throws BadRequestException{

        if (servicoRepository.existsByNomeServicoIgnoreCase(servicoDtoRequest.getNomeServico())){
            throw new BadRequestException("Serviço já existe");
        }

        // salvando no banco
        return servicoRepository.save(ServicoEntity.builder()
                        .nomeServico(servicoDtoRequest.getNomeServico())
                        .valorServico(servicoDtoRequest.getValorServico())
                        .duracaoMinutos(servicoDtoRequest.getDuracaoMinutos())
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
                       .duracaoMinutos(servicoEntity.getDuracaoMinutos())
               .build())
               .toList();

    }

    // Buscar por id
    public Optional<ServicoDtoResponse> buscaServicoId(Long id) throws NotFoundException{

        if (!servicoRepository.existsById(id)){
            throw new NotFoundException("Id não encontrado");
        }
        // fazendo a mudança de entity para ServiceDtoResponse atraves do map
        return servicoRepository.findById(id).map(servicoEntity -> ServicoDtoResponse.builder()
                .idServico(servicoEntity.getIdServico())
                .nomeServico(servicoEntity.getNomeServico())
                .valorServico(servicoEntity.getValorServico())
                .duracaoMinutos(servicoEntity.getDuracaoMinutos())
                .build());
    }
    // deletar servico por id
    @Transactional
    public void deletarServicoId(Long id) throws NotFoundException{

        if (!servicoRepository.existsById(id)){
            throw new NotFoundException("Id " + id + " não Encontrado");
        }

        servicoRepository.deleteById(id);
    }

    @Transactional
    public ServicoDtoResponse atualizarServico( ServicoDtoResponse servicoDtoResponse) throws NotFoundException{

        if (servicoRepository.existsByNomeServicoIgnoreCase(servicoDtoResponse.getNomeServico())){
            throw new BadRequestException("Serviço Já existe!");
        }

        // fazendo o objeto entity receber os atributos do serviço que tem aquele id
        ServicoEntity servicoEntity = servicoRepository.findById(servicoDtoResponse.getIdServico()).orElseThrow(() -> new NotFoundException("Serviço não encontrado!"));

        // depois atualizamos para os campos que desejamos atualizar
        servicoEntity.setNomeServico(servicoDtoResponse.getNomeServico());
        servicoEntity.setValorServico(servicoDtoResponse.getValorServico());
        servicoEntity.setDuracaoMinutos(servicoDtoResponse.getDuracaoMinutos());

        // salvando o os campos atualizados no banco de dados
        servicoRepository.save(servicoEntity);

        // retornando o serviço com os valores atualizados
        return ServicoDtoResponse.builder()
                .idServico(servicoEntity.getIdServico())
                .nomeServico(servicoEntity.getNomeServico())
                .valorServico(servicoEntity.getValorServico())
                .duracaoMinutos(servicoEntity.getDuracaoMinutos())
                .build();


    }




}
