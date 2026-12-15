package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ServicoRepository extends JpaRepository<ServicoEntity,Long> {

    // Impedir de criar serviço com o mesmo nome, ignoranda caseSensitive
    boolean existsByNomeServicoIgnoreCase(String nomeServico);

    // Impedir que uma lasher que não possua determinado serviço no seu catalogo de serviços
    // receba um agendamento a qual ela não possui atraves dos id de serviços
    boolean existsByIdServicoAndLasher_IdLasher(Long idServico, Long idLasher);
}
