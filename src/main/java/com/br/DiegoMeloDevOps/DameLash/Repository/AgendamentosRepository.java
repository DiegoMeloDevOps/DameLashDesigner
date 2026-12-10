package com.br.DiegoMeloDevOps.DameLash.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.AgendamentosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentosRepository extends JpaRepository<AgendamentosEntity, Long> {
}
