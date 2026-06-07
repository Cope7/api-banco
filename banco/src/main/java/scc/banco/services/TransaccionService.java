package scc.banco.services;


import scc.banco.dto.TransaccionDTO;
import scc.banco.exceptions.ResourceNotFoundException;
import scc.banco.models.CuentaBancariaModel;
import scc.banco.models.TransaccionModel;
import scc.banco.repositories.ICuentaBancariaRepository;
import scc.banco.repositories.ITransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransaccionService {

	@Autowired
	private ITransaccionRepository transaccionRepository;

	@Autowired
	private ICuentaBancariaRepository cuentaRepository;

	public List<TransaccionModel> obtenerTransacciones() {
		return transaccionRepository.findAll();
	}
	public TransaccionModel obtenerTransaccionPorId(Integer id) {
	    return transaccionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada con ID: " + id));
	}


	public TransaccionModel realizarTransaccion(TransaccionDTO dto) {
	    if (dto.getImporte() == null || dto.getImporte().compareTo(BigDecimal.ZERO) <= 0) {
	        throw new IllegalArgumentException("El importe debe ser mayor que cero");
	    }

	    CuentaBancariaModel origen = cuentaRepository.findById(dto.getCuentaOrigenId())
	        .orElseThrow(() -> new ResourceNotFoundException("Cuenta origen no encontrada"));

	    CuentaBancariaModel destino = null;
	    if (dto.getCuentaDestinoId() != null) {
	        if (dto.getCuentaOrigenId().equals(dto.getCuentaDestinoId())) {
	            throw new IllegalArgumentException("La cuenta origen y destino no pueden ser la misma");
	        }
	        destino = cuentaRepository.findById(dto.getCuentaDestinoId())
	            .orElseThrow(() -> new ResourceNotFoundException("Cuenta destino no encontrada"));
	    }

	    if (origen.getSaldo().compareTo(dto.getImporte()) < 0) {
	        throw new IllegalArgumentException("Saldo insuficiente en la cuenta origen");
	    }

	    // Crear transacción
	    TransaccionModel transaccion = new TransaccionModel();
	    transaccion.setImporte(dto.getImporte());
	    transaccion.setConcepto(dto.getConcepto());
	    transaccion.setFecha(LocalDateTime.now());
	    transaccion.setCuentaOrigen(origen);
	    transaccion.setCuentaDestino(destino);

	    // Actualizar saldos
	    origen.setSaldo(origen.getSaldo().subtract(dto.getImporte()));
	    cuentaRepository.save(origen);

	    if (destino != null) {
	        destino.setSaldo(destino.getSaldo().add(dto.getImporte()));
	        cuentaRepository.save(destino);
	    }

	    return transaccionRepository.save(transaccion);
	}

	public void eliminarTransaccion(Integer id) {
		transaccionRepository.deleteById(id);
	}
}
