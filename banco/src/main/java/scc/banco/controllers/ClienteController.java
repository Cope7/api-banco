package scc.banco.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import scc.banco.models.ClienteModel;
import scc.banco.services.ClienteService;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteModel>> obtenerTodosClientes() {
        List<ClienteModel> clientes = this.clienteService.obtenerClientes();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteModel> obtenerClientePorId(@PathVariable Integer id) {
        ClienteModel cliente = this.clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity<ClienteModel> agregarCliente(@Valid @RequestBody ClienteModel nuevoCliente) {
        ClienteModel clienteGuardado = this.clienteService.agregarCliente(nuevoCliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteGuardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteModel> actualizarCliente(@PathVariable Integer id, @Valid @RequestBody ClienteModel cliente) {
        ClienteModel clienteActualizado = this.clienteService.actualizarCliente(id, cliente);
        return ResponseEntity.ok(clienteActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        this.clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
