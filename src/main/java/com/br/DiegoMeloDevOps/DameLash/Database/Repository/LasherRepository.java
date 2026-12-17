package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.LasherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LasherRepository extends JpaRepository<LasherEntity,Long> {

    // - Localiza a Lasher pelo ID.
    //- Verifica se o ID do serviço está dentro da coleção idServicos.
    //- Retorna true se encontrar e false caso contrário.

    @Query("""
        SELECT CASE WHEN COUNT(l) > 0 THEN true ELSE false END
        FROM LasherEntity l
        WHERE l.idLasher = :idLasher
        AND :idServico MEMBER OF l.idServicos
    """)
    boolean possuiServico(
            @Param("idLasher") Long idLasher,
            @Param("idServico") Long idServico
    );


}
