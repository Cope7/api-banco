package scc.banco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import scc.banco.models.CuentaBancariaModel;

import java.util.Optional;
import java.util.Set;

@Repository
public interface ICuentaBancariaRepository extends JpaRepository<CuentaBancariaModel, Integer> {
	Optional<CuentaBancariaModel> findByNumeroCuenta(String numeroCuenta);
	Set<CuentaBancariaModel> findByClienteId(Integer clienteId);
}