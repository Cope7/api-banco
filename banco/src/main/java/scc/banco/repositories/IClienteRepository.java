package scc.banco.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import scc.banco.models.ClienteModel;

import java.util.Optional;

@Repository
public interface IClienteRepository extends JpaRepository<ClienteModel, Integer> {
    Optional<ClienteModel> findByDni(String dni);
    Optional<ClienteModel> findByEmail(String email);
}
