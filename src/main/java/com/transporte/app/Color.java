package com.transporte.app;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "color")
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_color")
    private Long id;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreColor() {
		return nombreColor;
	}

	public void setNombreColor(String nombreColor) {
		this.nombreColor = nombreColor;
	}

	public List<Vehiculo> getVehiculos() {
		return vehiculos;
	}

	public void setVehiculos(List<Vehiculo> vehiculos) {
		this.vehiculos = vehiculos;
	}

	@Column(name = "nombre_color", length = 30, nullable = false)
    private String nombreColor;

    // Relación Muchos a Muchos con Vehiculo (M:N)
    @ManyToMany(mappedBy = "colores")
    private List<Vehiculo> vehiculos;
    
    // IMPORTANTE: Generar Getters y Setters
}