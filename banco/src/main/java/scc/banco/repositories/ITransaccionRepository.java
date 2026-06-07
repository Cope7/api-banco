package scc.banco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import scc.banco.models.TransaccionModel;

import java.util.List;

@Repository
public interface ITransaccionRepository extends JpaRepository<TransaccionModel, Integer> {
	List<TransaccionModel> findByCuentaOrigenId(Integer cuentaId);
	List<TransaccionModel> findByCuentaDestinoId(Integer cuentaId);
}
