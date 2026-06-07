package scc.banco.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacciones")
public class TransaccionModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "El importe no puede ser null")
    @DecimalMin(value = "0.01", message = "El importe debe ser mayor que 0")
    @Column(name = "importe", nullable = false, precision = 12, scale = 2)
    private BigDecimal importe;

    @NotNull(message = "La fecha de la transacción no puede ser null")
    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    @Size(max = 255, message = "El concepto no puede tener más de 255 caracteres")
    @Column(name = "concepto", length = 255)
    private String concepto;

    // Relación con la cuenta origen
    @ManyToOne
    @JoinColumn(name = "cuenta_origen_id", nullable = false)
    private CuentaBancariaModel cuentaOrigen;

    // Relación con la cuenta destino (puede ser null si es un retiro o depósito)
    @ManyToOne
    @JoinColumn(name = "cuenta_destino_id")
    private CuentaBancariaModel cuentaDestino;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public BigDecimal getImporte() {
		return importe;
	}

	public void setImporte(BigDecimal importe) {
		this.importe = importe;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public CuentaBancariaModel getCuentaOrigen() {
		return cuentaOrigen;
	}

	public void setCuentaOrigen(CuentaBancariaModel cuentaOrigen) {
		this.cuentaOrigen = cuentaOrigen;
	}

	public CuentaBancariaModel getCuentaDestino() {
		return cuentaDestino;
	}

	public void setCuentaDestino(CuentaBancariaModel cuentaDestino) {
		this.cuentaDestino = cuentaDestino;
	}

   
}
