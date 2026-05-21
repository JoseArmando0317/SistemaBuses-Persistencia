package com.transporte.app;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "marca")
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_marca")
    private Long id;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreMarca() {
		return nombreMarca;
	}

	public void setNombreMarca(String nombreMarca) {
		this.nombreMarca = nombreMarca;
	}

	public List<Vehiculo> getVehiculos() {
		return vehiculos;
	}

	public void setVehiculos(List<Vehiculo> vehiculos) {
		this.vehiculos = vehiculos;
	}

	@Column(name = "nombre_marca", length = 50, nullable = false, unique = true)
    private String nombreMarca;

    // Relación Uno a Muchos con Vehiculo (1:N)
    @OneToMany(mappedBy = "marca", cascade = CascadeType.ALL)
    private List<Vehiculo> vehiculos;
    
    // IMPORTANTE: Generar Getters y Setters
}