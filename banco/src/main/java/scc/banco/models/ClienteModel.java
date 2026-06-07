package scc.banco.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "clientes")
public class ClienteModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "El nombre no puede ser null")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotNull(message = "El email no puede ser null")
    @Email(message = "Debe ser un email válido")
    @Size(max = 100, message = "El email no debe tener más de 100 caracteres")
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @NotNull(message = "El DNI no puede ser null")
    @Size(min = 8, max = 12, message = "El DNI debe tener entre 8 y 12 caracteres")
    @Column(name = "dni", nullable = false, unique = true, length = 12)
    private String dni;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CuentaBancariaModel> cuentas;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public List<CuentaBancariaModel> getCuentas() {
		return cuentas;
	}

	public void setCuentas(List<CuentaBancariaModel> cuentas) {
		this.cuentas = cuentas;
	}

    
}

