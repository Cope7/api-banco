package scc.banco.services;

import scc.banco.exceptions.ResourceNotFoundException;
import scc.banco.models.CuentaBancariaModel;
import scc.banco.repositories.ICuentaBancariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaBancariaService {

    @Autowired
    private ICuentaBancariaRepository cuentaRepository;

    public List<CuentaBancariaModel> obtenerCuentas() {
        return this.cuentaRepository.findAll();
    }

    public CuentaBancariaModel obtenerCuentaPorId(Integer id) {
        return this.cuentaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con ID: " + id));
    }

    public CuentaBancariaModel agregarCuenta(CuentaBancariaModel cuenta) {
        if (cuentaRepository.findByNumeroCuenta(cuenta.getNumeroCuenta()).isPresent()) {
            throw new IllegalArgumentException("Número de cuenta ya existe");
        }
        return this.cuentaRepository.save(cuenta);
    }


    public CuentaBancariaModel actualizarCuenta(Integer id, CuentaBancariaModel nuevaCuenta) {
        CuentaBancariaModel cuentaExistente = obtenerCuentaPorId(id);
        cuentaExistente.setNumeroCuenta(nuevaCuenta.getNumeroCuenta());
        cuentaExistente.setSaldo(nuevaCuenta.getSaldo());
        cuentaExistente.setCliente(nuevaCuenta.getCliente());

        return this.cuentaRepository.save(cuentaExistente);
    }

    public void eliminarCuenta(Integer id) {
        this.cuentaRepository.deleteById(id);
    }
}
