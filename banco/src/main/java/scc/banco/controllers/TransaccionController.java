package scc.banco.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import scc.banco.dto.TransaccionDTO;
import scc.banco.models.TransaccionModel;
import scc.banco.services.TransaccionService;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @GetMapping
    public ResponseEntity<List<TransaccionModel>> obtenerTodasTransacciones() {
        List<TransaccionModel> transacciones = this.transaccionService.obtenerTransacciones();
        return ResponseEntity.ok(transacciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransaccionModel> obtenerTransaccionPorId(@PathVariable Integer id) {
        TransaccionModel transaccion = this.transaccionService.obtenerTransaccionPorId(id);
        return ResponseEntity.ok(transaccion);
    }

    @PostMapping
    public ResponseEntity<TransaccionModel> realizarTransaccion(@Valid @RequestBody TransaccionDTO dto) {
        TransaccionModel transaccion = transaccionService.realizarTransaccion(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaccion);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTransaccion(@PathVariable Integer id) {
        this.transaccionService.eliminarTransaccion(id);
        return ResponseEntity.noContent().build();
    }
}
