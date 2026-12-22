package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<ClientesEntity,Long> {

    // verificar se não tem algum outro cliente usando este email com este id
    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailAndIdClienteNot(String email, Long id);

}
