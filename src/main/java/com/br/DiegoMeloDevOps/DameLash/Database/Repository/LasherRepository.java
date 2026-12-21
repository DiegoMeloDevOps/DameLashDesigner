package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LasherRepository
        extends JpaRepository<LasherEntity, Long> {

    boolean existsByIdLasherAndServico_IdServico(
            Long idLasher, Long idServico);
}
