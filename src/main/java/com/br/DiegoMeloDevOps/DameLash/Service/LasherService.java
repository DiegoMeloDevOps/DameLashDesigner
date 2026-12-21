package com.br.DiegoMeloDevOps.DameLash.Service;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.LasherRepository;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ServicoRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.LashDtosResponse;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor

@Service
public class LasherService {

    private final LasherRepository lasherRepository;
    private final ServicoRepository servicoRepository;

    @Transactional
    public LashDtosResponse criarLash(LashDtoRequest request) {

        ServicoEntity servico = servicoRepository
                .findById(request.getIdServico())
                .orElseThrow(() ->
                        new NotFoundException("Serviço não encontrado!"));

        LasherEntity lasher = LasherEntity.builder()
                .nome(request.getNome())
                .telefone(request.getTelefone())
                .email(request.getEmail())
                .servico(servico)
                .build();

        LasherEntity salvo = lasherRepository.save(lasher);

        return LashDtosResponse.builder()
                .idLasher(salvo.getIdLasher())
                .nome(salvo.getNome())
                .telefone(salvo.getTelefone())
                .email(salvo.getEmail())
                .idServico(salvo.getServico().getIdServico())
                .agendamentos(salvo.getAgendamentosList())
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
                .idServico(lasherEntity.getServico().getIdServico())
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

    @Transactional
    public LashDtosResponse atualizarLasher(
            LashDtoRequest request, Long id) {

        LasherEntity lash = lasherRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Lasher não encontrada!"));

        ServicoEntity servico = servicoRepository
                .findById(request.getIdServico())
                .orElseThrow(() ->
                        new NotFoundException("Serviço não encontrado!"));

        lash.setNome(request.getNome());
        lash.setTelefone(request.getTelefone());
        lash.setEmail(request.getEmail());
        lash.setServico(servico);

        LasherEntity atualizado = lasherRepository.save(lash);

        return LashDtosResponse.builder()
                .idLasher(atualizado.getIdLasher())
                .nome(atualizado.getNome())
                .telefone(atualizado.getTelefone())
                .email(atualizado.getEmail())
                .idServico(atualizado.getServico().getIdServico())
                .agendamentos(atualizado.getAgendamentosList())
                .build();
    }

    public LashDtosResponse buscarLashId(Long id) throws NotFoundException{

        LasherEntity lasher = lasherRepository.findById(id).orElseThrow(() -> new NotFoundException("Id "+id+" Não Encontrado!"));

        return LashDtosResponse.builder()
                .idLasher(id)
                .nome(lasher.getNome())
                .telefone(lasher.getTelefone())
                .email(lasher.getEmail())
                .idServico(lasher.getServico().getIdServico())
                .agendamentos(lasher.getAgendamentosList())
                .build();

    }

    public void deletarLash(Long id) throws NotFoundException{

        if (!lasherRepository.existsById(id)){
            throw new NotFoundException("Id "+id+" Não Encontrado!");
        }

        lasherRepository.deleteById(id);

    }


}
