package com.tienda.api.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.Set;

@Entity
@Table(name = "clientes")
@Data // Lombok: genera getters, setters, toString, etc.
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // VALIDACIÓN: No puede ser nulo ni estar vacío.
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 3, message = "El nombre debe tener al menos 3 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    private String apellido;

    @NotBlank(message = "El DUI no puede estar vacío")
    @Size(min = 10, max = 10, message = "El DUI debe tener 10 caracteres")
    @Column(unique = true) // El DNI debe ser único
    private String dui;

    // Un cliente puede tener muchas facturas
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Factura> facturas;
}