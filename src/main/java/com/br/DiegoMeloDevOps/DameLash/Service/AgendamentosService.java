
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


    // metodo para impedir que dois agendamentos sejam agendados no mesmo horario ou sobreposto sobre outro horario de agendamento
    private void validarDisponibilidade(
            Long idLasher,
            LocalDateTime novoInicio,
            Integer duracaoMinutos,
            Long idAgendamentoAtual
    ) throws BadRequestException {

        // verifica se os valores não estão vazios
        if (novoInicio == null || duracaoMinutos == null || duracaoMinutos <= 0) {
            throw new BadRequestException("Data e duração do agendamento são obrigatórias!");
        }

        // Calcula o término do novo atendimento
        LocalDateTime novoFim = novoInicio.plusMinutes(duracaoMinutos);

        // Busca os agendamentos da Lasher que não estão cancelados
        List<AgendamentosEntity> agendamentos =
                agendamentosRepository.findByLasher_IdLasherAndStatusAgendamentoNot(
                        idLasher, StatusAgendamento.CANCELADO);

        for (AgendamentosEntity agendamento : agendamentos) {

            LocalDateTime inicioExistente = agendamento.getDataAgendamento();

            // Ignora o próprio agendamento durante a atualização
            if (idAgendamentoAtual != null &&
                    agendamento.getIdAgendamento().equals(idAgendamentoAtual)) {
                continue;
            }

            LocalDateTime fimExistente =
                    inicioExistente.plusMinutes(agendamento.getDuracaoMinutos());

            boolean existeConflito =
                    inicioExistente.isBefore(novoFim) && fimExistente.isAfter(novoInicio);

            if (existeConflito) {
                throw new BadRequestException("A Lasher Já possui um agendamento neste Horário, por favor agende outro");
            }
        }
    }

    @Transactional
    public AgendamentoDtoResponse criarAgendamento(AgendamentoDtoRequest agendamentoDtoRequest) {

        // valida se os id são existentes atraves de cada repository proprio de cada entity

        ClientesEntity clientesEntity = clientesRepository.findById(agendamentoDtoRequest.getIdCliente())
                .orElseThrow(() -> new NotFoundException("Cliente Não Encotrado"));

        LasherEntity lasherEntity = lasherRepository.findById(agendamentoDtoRequest.getIdLasher())
                .orElseThrow(() -> new NotFoundException("Lasher não Encontrada"));

        ServicoEntity servicoEntity = servicoRepository.findById(agendamentoDtoRequest.getIdServico())
                .orElseThrow(() -> new NotFoundException("Serviço Não Encontrado"));

        // verificar se a lasher que está sendo agendada tem aquele serviço
        // se o retorno do metodo que verifica se a lasher tem aquele serviço retornar false
        if (!lasherRepository.existsByIdLasherAndServico_IdServico(
                agendamentoDtoRequest.getIdLasher(), agendamentoDtoRequest.getIdServico())) {

            throw new BadRequestException(
                    "A lasher não possui este serviço! Por favor, escolha outra lasher para te atender!"
            );
        }

        // impede que o campo fique vazio
        if (agendamentoDtoRequest.getDataAgendamento() == null) {
            throw new BadRequestException("A data do agendamento é obrigatória!");
        }

        // impede marcar horario no passado
        // se o agendamento o campo data for antes da data atual, lance a exceção
        if (agendamentoDtoRequest.getDataAgendamento().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Não é possivel agendar em Datas Passadas!");
        }

        // verifica se possui hora disponivel
        validarDisponibilidade(
                lasherEntity.getIdLasher(),
                agendamentoDtoRequest.getDataAgendamento(),
                servicoEntity.getDuracaoMinutos(),
                null
        );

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

    public AgendamentoDtoResponse buscarPorId(Long id) throws NotFoundException {

        // o metodo repository retorna informações do tipo entity, então precisamos de um objeto do tipo entity para receber as informações
        AgendamentosEntity agendamento = agendamentosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id " + id + " Não Encontrado"));

        // depois passamos os atributos do entity para o Dto response por boas praticas,
        // em vez de retornar diretamente o objeto que representa a tabela
        return AgendamentoDtoResponse.builder()
                .idAgendamento(agendamento.getIdAgendamento())
                .idCliente(agendamento.getCliente().getIdCliente())
                .idLasher(agendamento.getLasher().getIdLasher())
                .idServico(agendamento.getServico().getIdServico())
                .statusAgendamento(agendamento.getStatusAgendamento())
                .nomeServico(agendamento.getNomeServico())
                .dataAgendamento(agendamento.getDataAgendamento())
                .valorServico(agendamento.getValorServico())
                .duracaoMinutos(agendamento.getDuracaoMinutos())
                .build();
    }

    @Transactional
    public AgendamentoDtoResponse atualizarAgendamento(AgendamentoDtoRequest agendamentoDtoRequest,Long id) throws NotFoundException {

        // faz a entity receber os atributos dos agendamentos
        AgendamentosEntity agendamentos = agendamentosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Id " + id+ " Não Encontrado!"));

        // busca cliente
        ClientesEntity cliente = clientesRepository.findById(agendamentoDtoRequest.getIdCliente())
                .orElseThrow(() -> new NotFoundException(
                        "Id " + agendamentoDtoRequest.getIdCliente() + " Não Encontrado!"));

        // busca Lasher
        LasherEntity lasher = lasherRepository.findById(agendamentoDtoRequest.getIdLasher())
                .orElseThrow(() -> new NotFoundException(
                        "Id " + agendamentoDtoRequest.getIdLasher() + " Não Encontrado!"));

        // busca serviço
        ServicoEntity servico = servicoRepository.findById(agendamentoDtoRequest.getIdServico())
                .orElseThrow(() -> new NotFoundException(
                        "Id " + agendamentoDtoRequest.getIdServico() + " Não Encontrado!"));

        // verifica se a lasher possui este serviço
        if (!lasherRepository.existsByIdLasherAndServico_IdServico(
                agendamentoDtoRequest.getIdLasher(),
                    agendamentoDtoRequest.getIdServico())) {
            throw new BadRequestException("Lasher não possui este serviço!");
        }

        // verifica se a data foi preenchida
        if (agendamentoDtoRequest.getDataAgendamento() == null) {
            throw new BadRequestException("A data tem que ser preenchida!");
        }

        // impede de marcar em data passada
        if (agendamentoDtoRequest.getDataAgendamento().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Não é possivel agendar em Datas passadas!");
        }

        // Valida disponibilidade ignorando o próprio agendamento
        validarDisponibilidade(
                lasher.getIdLasher(),
                agendamentoDtoRequest.getDataAgendamento(),
                servico.getDuracaoMinutos(),
                agendamentos.getIdAgendamento()
        );

        // atualiza os dados do agendamento
        agendamentos.setDataAgendamento(agendamentoDtoRequest.getDataAgendamento());
        // foi recebido na verificação do findById
        agendamentos.setCliente(cliente);
        agendamentos.setLasher(lasher);
        agendamentos.setServico(servico);

        agendamentos.setNomeServico(servico.getNomeServico());
        agendamentos.setValorServico(servico.getValorServico());
        agendamentos.setDuracaoMinutos(servico.getDuracaoMinutos());

        // Atualiza o status caso tenha sido informado
        if (agendamentos.getStatusAgendamento() != null) {
            agendamentos.setStatusAgendamento(agendamentos.getStatusAgendamento());
        }

        // salva a entity com os dados atualizados no banco
        agendamentosRepository.save(agendamentos);

        // e retornar a entity atualizada
        return AgendamentoDtoResponse.builder()
                .idAgendamento(agendamentos.getIdAgendamento())
                .idCliente(agendamentos.getCliente().getIdCliente())
                .idLasher(agendamentos.getLasher().getIdLasher())
                .idServico(agendamentos.getServico().getIdServico())
                .statusAgendamento(agendamentos.getStatusAgendamento())
                .nomeServico(agendamentos.getNomeServico())
                .dataAgendamento(agendamentos.getDataAgendamento())
                .valorServico(agendamentos.getValorServico())
                .duracaoMinutos(agendamentos.getDuracaoMinutos())
                .build();
    }

    public List<AgendamentoDtoResponse> listarAgendamentos() throws NotFoundException {

        if (agendamentosRepository.findAll().isEmpty()) {
            throw new NotFoundException("Nenhum Agendamento Encontrado!");
        }

        List<AgendamentosEntity> agendamento = agendamentosRepository.findAll();

        return agendamento.stream().map(agendamentosEntity -> AgendamentoDtoResponse.builder()
                .idAgendamento(agendamentosEntity.getIdAgendamento())
                .idCliente(agendamentosEntity.getCliente().getIdCliente())
                .idLasher(agendamentosEntity.getLasher().getIdLasher())
                .idServico(agendamentosEntity.getServico().getIdServico())
                .statusAgendamento(agendamentosEntity.getStatusAgendamento())
                .nomeServico(agendamentosEntity.getNomeServico())
                .dataAgendamento(agendamentosEntity.getDataAgendamento())
                .valorServico(agendamentosEntity.getValorServico())
                .duracaoMinutos(agendamentosEntity.getDuracaoMinutos())
                .build()).toList();
    }
    @Transactional
    public void deletarAgendamento(Long id) throws NotFoundException{

        if (!agendamentosRepository.existsById(id)){
            throw new NotFoundException("Id "+id+" Não Encontrado!");
        }

        agendamentosRepository.deleteById(id);

    }

    @Transactional
    public AgendamentoDtoResponse cancelarAgendamento(Long id) {

        AgendamentosEntity agendamento = agendamentosRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Agendamento não encontrado!"));

        if (agendamento.getStatusAgendamento() == StatusAgendamento.CANCELADO) {
            return buscarPorId(id);
        }

        if (agendamento.getStatusAgendamento() != StatusAgendamento.PENDENTE
                && agendamento.getStatusAgendamento() != StatusAgendamento.CONFIRMADO) {

            throw new BadRequestException(
                    "Este agendamento não pode ser cancelado!");
        }

        agendamento.setStatusAgendamento(StatusAgendamento.CANCELADO);

        agendamentosRepository.save(agendamento);

        return buscarPorId(id);
    }

    @Transactional
    public AgendamentoDtoResponse confirmarAgendamento(Long id) {

        AgendamentosEntity agendamento = agendamentosRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Agendamento não encontrado!"));

        if (agendamento.getStatusAgendamento() != StatusAgendamento.PENDENTE) {
            throw new BadRequestException(
                    "Somente agendamentos pendentes podem ser confirmados!");
        }

        agendamento.setStatusAgendamento(StatusAgendamento.CONFIRMADO);

        agendamentosRepository.save(agendamento);

        return buscarPorId(id);
    }

    @Transactional
    public AgendamentoDtoResponse concluirAgendamento(Long id){

        AgendamentosEntity agendamentos = agendamentosRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Id "+id+" Não Encontrado!"));

        if (agendamentos.getStatusAgendamento() != StatusAgendamento.CONFIRMADO){
            throw new BadRequestException("Somente Agendamentos Confirmados podem ser Concluidos!");
        }

        agendamentos.setStatusAgendamento(StatusAgendamento.CONCLUIDO);

        agendamentosRepository.save(agendamentos);

        return AgendamentoDtoResponse.builder()
                .idAgendamento(agendamentos.getIdAgendamento())
                .idAgendamento(agendamentos.getIdAgendamento())
                .idCliente(agendamentos.getCliente().getIdCliente())
                .idLasher(agendamentos.getLasher().getIdLasher())
                .idServico(agendamentos.getServico().getIdServico())
                .statusAgendamento(agendamentos.getStatusAgendamento())
                .nomeServico(agendamentos.getNomeServico())
                .dataAgendamento(agendamentos.getDataAgendamento())
                .valorServico(agendamentos.getValorServico())
                .duracaoMinutos(agendamentos.getDuracaoMinutos())
                .build();


    }


}
