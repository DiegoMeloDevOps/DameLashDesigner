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
    public ServicoDtoResponse criarServico(ServicoDtoRequest servicoDtoRequest) throws BadRequestException{

        ServicoEntity servico = new ServicoEntity();

        if (servicoRepository.existsByNomeServicoIgnoreCase(servicoDtoRequest.getNomeServico())){
            throw new BadRequestException("Serviço já existe");
        }

        servico.setNomeServico(servicoDtoRequest.getNomeServico());
        servico.setDuracaoMinutos(servicoDtoRequest.getDuracaoMinutos());
        servico.setValorServico(servicoDtoRequest.getValorServico());

        servicoRepository.save(servico);

        return ServicoDtoResponse.builder()
                .idServico(servico.getIdServico())
                .nomeServico(servico.getNomeServico())
                .valorServico(servico.getValorServico())
                .duracaoMinutos(servico.getDuracaoMinutos())
                .build();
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
    public ServicoDtoResponse atualizarServico( ServicoDtoRequest servicoDtoRequest,Long id) throws NotFoundException{

        ServicoEntity servico = servicoRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Serviço não encontrado!"));

        if (servicoRepository.existsByNomeServicoIgnoreCaseAndIdServicoNot(
                servicoDtoRequest.getNomeServico(),id)) {

            throw new BadRequestException("Serviço já existe!");
        }

        servico.setNomeServico(servicoDtoRequest.getNomeServico());
        servico.setValorServico(servicoDtoRequest.getValorServico());
        servico.setDuracaoMinutos(servicoDtoRequest.getDuracaoMinutos());

        ServicoEntity atualizado = servicoRepository.save(servico);

        return ServicoDtoResponse.builder()
                .idServico(atualizado.getIdServico())
                .nomeServico(atualizado.getNomeServico())
                .valorServico(atualizado.getValorServico())
                .duracaoMinutos(atualizado.getDuracaoMinutos())
                .build();
    }


    }





