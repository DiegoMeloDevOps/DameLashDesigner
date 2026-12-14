package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ServicoRepository extends JpaRepository<ServicoEntity,Long> {

    boolean existsByNomeServicoIgnoreCase(String nomeServico);
}
