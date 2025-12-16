package com.bank.bankproductsapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidad JPA que representa un cliente del banco.
 * Esta clase mapea la tabla 'clientes' en la base de datos
 * y contiene toda la información personal y financiera del cliente.
 *
 * @author Equipo de Desarrollo Bancario
 * @version 1.0.0
 */
@Data
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 100, message = "Los apellidos no pueden exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String apellidos;

    @NotBlank(message = "El número de identificación es obligatorio")
    @Size(max = 20, message = "El número de identificación no puede exceder 20 caracteres")
    @Column(name = "numero_identificacion", nullable = false, length = 20, unique = true)
    private String numeroIdentificacion;

    @NotBlank(message = "El tipo de identificación es obligatorio")
    @Size(max = 10, message = "El tipo de identificación no puede exceder 10 caracteres")
    @Column(name = "tipo_identificacion", nullable = false, length = 10)
    private String tipoIdentificacion;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 200, message = "La dirección no puede exceder 200 caracteres")
    @Column(nullable = false, length = 200)
    private String direccion;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(max = 20, message = "El teléfono no puede exceder 20 caracteres")
    @Column(nullable = false, length = 20)
    private String telefono;

    @Email(message = "El email debe tener un formato válido")
    @Column(length = 100)
    private String email;

    @NotNull(message = "El ingreso mensual es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El ingreso mensual debe ser mayor a 0")
    @Column(name = "ingreso_mensual", nullable = false, precision = 15, scale = 2)
    private BigDecimal ingresoMensual;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro = LocalDate.now();

    @Column(nullable = false)
    private Boolean activo = true;

    // Relación muchos a muchos con productos bancarios
    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    @JoinTable(
        name = "cliente_productos",
        joinColumns = @JoinColumn(name = "cliente_id"),
        inverseJoinColumns = @JoinColumn(name = "producto_id")
    )
    private Set<ProductoBancario> productosContratados = new HashSet<>();

    // Relación uno a muchos con transacciones
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<Transaccion> transacciones = new HashSet<>();

    /**
     * Calcula la edad del cliente basada en la fecha de nacimiento
     * @return edad en años
     */
    public int getEdad() {
        return LocalDate.now().getYear() - fechaNacimiento.getYear();
    }

    /**
     * Verifica si el cliente es mayor de edad
     * @return true si es mayor de 18 años
     */
    public boolean esMayorDeEdad() {
        return getEdad() >= 18;
    }

    /**
     * Agrega un producto bancario al cliente
     * @param producto el producto a agregar
     */
    public void agregarProducto(ProductoBancario producto) {
        productosContratados.add(producto);
        producto.getClientes().add(this);
    }

    /**
     * Remueve un producto bancario del cliente
     * @param producto el producto a remover
     */
    public void removerProducto(ProductoBancario producto) {
        productosContratados.remove(producto);
        producto.getClientes().remove(this);
    }
}
