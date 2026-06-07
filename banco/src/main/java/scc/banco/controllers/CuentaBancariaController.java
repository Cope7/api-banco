package scc.banco.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import scc.banco.models.CuentaBancariaModel;
import scc.banco.services.CuentaBancariaService;

@RestController
@RequestMapping("/api/cuenta")
public class CuentaBancariaController {

	@Autowired
	private CuentaBancariaService cuentaService;

	@GetMapping
	public ResponseEntity<List<CuentaBancariaModel>> obtenerTodasCuentas() {
		List<CuentaBancariaModel> cuentas = this.cuentaService.obtenerCuentas();
		return ResponseEntity.ok(cuentas);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CuentaBancariaModel> obtenerCuentaPorId(@PathVariable Integer id) {
		CuentaBancariaModel cuenta = this.cuentaService.obtenerCuentaPorId(id);
		return ResponseEntity.ok(cuenta);
	}

	@PostMapping
	public ResponseEntity<CuentaBancariaModel> agregarCuenta(@Valid @RequestBody CuentaBancariaModel nuevaCuenta) {
		CuentaBancariaModel cuentaGuardada = this.cuentaService.agregarCuenta(nuevaCuenta);
		return ResponseEntity.status(HttpStatus.CREATED).body(cuentaGuardada);
	}

	@PutMapping("/{id}")
	public ResponseEntity<CuentaBancariaModel> actualizarCuenta(@PathVariable Integer id,@Valid @RequestBody CuentaBancariaModel cuenta) {
		CuentaBancariaModel cuentaActualizada = this.cuentaService.actualizarCuenta(id, cuenta);
		return ResponseEntity.ok(cuentaActualizada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarCuenta(@PathVariable Integer id) {
		this.cuentaService.eliminarCuenta(id);
		return ResponseEntity.noContent().build();
	}
}
