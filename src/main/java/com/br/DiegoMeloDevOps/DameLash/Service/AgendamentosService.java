package com.br.DiegoMeloDevOps.DameLash.Service;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.AgendamentosRepository;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ClientesRepository;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.LasherRepository;
import com.br.DiegoMeloDevOps.DameLash.Database.Repository.ServicoRepository;
import com.br.DiegoMeloDevOps.DameLash.Dtos.AgendamentoDtoRequest;
import com.br.DiegoMeloDevOps.DameLash.Dtos.AgendamentoDtoResponse;
import com.br.DiegoMeloDevOps.DameLash.Enums.StatusAgendamento;
import com.br.DiegoMeloDevOps.DameLash.Exception.BadRequestException;
import com.br.DiegoMeloDevOps.DameLash.Exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AgendamentosService {

    // para criar um agendamento precisamos confirmarmos se o atributo é valido / existente
    // precisamos verificar atraves de cada repositoy de cada entity
    private final AgendamentosRepository agendamentosRepository;
    private final ClientesRepository clientesRepository;
    private final LasherRepository lasherRepository;
    private final ServicoRepository servicoRepository;

    private void validarDisponibilidade(Long idLasher, LocalDateTime novoInicio, Integer duracaoMinutos) throws BadRequestException {

        // verifica se os valores não estão vazios
        if (novoInicio == null || duracaoMinutos == null || duracaoMinutos <= 0) {
            throw new BadRequestException("Data e duração do agendamento são obrigatórias!");
        }


        // Calcula o término do novo atendimento
        LocalDateTime novoFim = novoInicio.plusMinutes(duracaoMinutos);

        // Busca os agendamentos da Lasher que não estão cancelados
        List<AgendamentosEntity> agendamentos = agendamentosRepository.findByLasher_IdLasherAndStatusAgendamentoNot(idLasher, StatusAgendamento.CANCELADO);

        for(AgendamentosEntity agendamento: agendamentos){
            LocalDateTime inicioExistente = agendamento.getDataAgendamento();

            LocalDateTime fimExistente = inicioExistente.plusMinutes(agendamento.getDuracaoMinutos());

            boolean existeConflito = inicioExistente.isBefore(novoFim) && fimExistente.isAfter(novoInicio);

            if (existeConflito){
                throw new BadRequestException("A Lasher Já possui um agendamento neste Horário, por favor agende outro");
            }

        }



    }

    @Transactional
    public AgendamentoDtoResponse criarAgendamento(AgendamentoDtoRequest agendamentoDtoRequest){

        // valida se os id são existentes atraves de cada repository proprio de cada entity

        ClientesEntity clientesEntity = clientesRepository.findById(agendamentoDtoRequest.getIdCliente())
                .orElseThrow(() -> new  NotFoundException("Cliente Não Encotrado"));

        LasherEntity lasherEntity = lasherRepository.findById(agendamentoDtoRequest.getIdLasher())
                .orElseThrow(() -> new NotFoundException("Lasher não Encontrada"));

        ServicoEntity servicoEntity = servicoRepository.findById(agendamentoDtoRequest.getIdServico())
                .orElseThrow(()-> new NotFoundException("Serviço Não Encontrado"));

        // verificar se a lasher que está sendo agendada tem aquele serviço
        // se o retorno do metodo que verifica se a lasher tem aquele serviço retornar falase
        if(!servicoRepository.existsByIdServicoAndLasher_IdLasher(agendamentoDtoRequest.getIdServico(), agendamentoDtoRequest.getIdLasher())) {
            throw new BadRequestException("A lasher não possui este serviço! por favor escolha outra lasher para te atender!");
        }

        // impede que o campo fique vazio
        if (agendamentoDtoRequest.getDataAgendamento() == null) {
            throw new BadRequestException("A data do agendamento é obrigatória!");
        }


        // impede marcar horario no passado
        // se o agendamento o campo data for antes da data atual , lance a exceção
        if(agendamentoDtoRequest.getDataAgendamento().isBefore(LocalDateTime.now())){
            throw new BadRequestException("Não é possivel agendar em Datas Passadas!");
        }

        // verifica se possui hora disponivel
        validarDisponibilidade(lasherEntity.getIdLasher() , agendamentoDtoRequest.getDataAgendamento(),servicoEntity.getDuracaoMinutos());

        // Cria o agendamento
        AgendamentosEntity agendamento = AgendamentosEntity.builder()
                        .dataAgendamento(agendamentoDtoRequest.getDataAgendamento())
                                .nomeServico(servicoEntity.getNomeServico())
                .valorServico(servicoEntity.getValorServico())
                .duracaoMinutos(servicoEntity.getDuracaoMinutos())
                .statusAgendamento(StatusAgendamento.PENDENTE)
                .cliente(clientesEntity)
                .lasher(lasherEntity)
                .servico(servicoEntity)
        .build();

        AgendamentosEntity salvo = agendamentosRepository.save(agendamento);

        // retorna um dto do tipo resposta
        return AgendamentoDtoResponse.builder()
                .idAgendamento(salvo.getIdAgendamento())
                .dataAgendamento(salvo.getDataAgendamento())
                .nomeServico(salvo.getNomeServico())
                .valorServico(salvo.getValorServico())
                .duracaoMinutos(salvo.getDuracaoMinutos())
                .statusAgendamento(salvo.getStatusAgendamento())
                .idCliente(salvo.getCliente().getIdCliente())
                .idLasher(salvo.getLasher().getIdLasher())
                .idServico(salvo.getServico().getIdServico())
                .build();


    }


}
