package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;
import com.br.DiegoMeloDevOps.DameLash.Enums.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentosRepository extends JpaRepository<AgendamentosEntity, Long> {

    List<AgendamentosEntity> findByLasher_IdLasherAndStatusAgendamentoNot(Long idLasher, StatusAgendamento statusAgendamento);

}
