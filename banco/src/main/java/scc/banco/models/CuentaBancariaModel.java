package scc.banco.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "cuentas_bancarias")
public class CuentaBancariaModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "El número de cuenta no puede ser null")
    @Size(min = 10, max = 20, message = "El número de cuenta debe tener entre 10 y 20 caracteres")
    @Column(name = "numero_cuenta", nullable = false, unique = true, length = 20)
    private String numeroCuenta;

    @NotNull(message = "El tipo de cuenta no puede ser null")
    @Size(min = 3, max = 20, message = "El tipo debe tener entre 3 y 20 caracteres")
    @Column(name = "tipo", nullable = false, length = 20)
    private String tipo;

    @NotNull(message = "El saldo no puede ser null")
    @DecimalMin(value = "0.00", inclusive = true, message = "El saldo no puede ser negativo")
    @Column(name = "saldo", nullable = false, precision = 12, scale = 2)
    private BigDecimal saldo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteModel cliente;

    @OneToMany(mappedBy = "cuentaOrigen", cascade = CascadeType.ALL)
    private List<TransaccionModel> transaccionesOrigen;

    @OneToMany(mappedBy = "cuentaDestino", cascade = CascadeType.ALL)
    private List<TransaccionModel> transaccionesDestino;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	public ClienteModel getCliente() {
		return cliente;
	}

	public void setCliente(ClienteModel cliente) {
		this.cliente = cliente;
	}

	public List<TransaccionModel> getTransaccionesOrigen() {
		return transaccionesOrigen;
	}

	public void setTransaccionesOrigen(List<TransaccionModel> transaccionesOrigen) {
		this.transaccionesOrigen = transaccionesOrigen;
	}

	public List<TransaccionModel> getTransaccionesDestino() {
		return transaccionesDestino;
	}

	public void setTransaccionesDestino(List<TransaccionModel> transaccionesDestino) {
		this.transaccionesDestino = transaccionesDestino;
	}

    
}

