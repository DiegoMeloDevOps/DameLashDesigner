package com.br.DiegoMeloDevOps.DameLash.Database.Repository;

import com.br.DiegoMeloDevOps.DameLash.Database.Model.ClientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<ClientesEntity,Long> {
    boolean existsByEmail(String email);
}
