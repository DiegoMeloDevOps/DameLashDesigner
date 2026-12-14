package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LasherRepository extends JpaRepository<LasherEntity,Long> {
}
