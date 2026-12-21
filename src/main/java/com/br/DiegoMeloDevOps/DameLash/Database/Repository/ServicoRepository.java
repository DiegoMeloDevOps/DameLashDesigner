package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ServicoRepository
        extends JpaRepository<ServicoEntity, Long> {
    // verificar caso o serviço já exista, e ignorar o case Sensitive
    boolean existsByNomeServicoIgnoreCase(String nomeServico);

    // metodo para atualizar , ignora o idServiço desta forma consigo atualizar o preço e duração
    boolean existsByNomeServicoIgnoreCaseAndIdServicoNot(String nomeServico, Long idServico);


}
