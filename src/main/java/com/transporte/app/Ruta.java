package com.transporte.app;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "ruta")
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ruta")
    private Long id;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreRuta() {
		return nombreRuta;
	}

	public void setNombreRuta(String nombreRuta) {
		this.nombreRuta = nombreRuta;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public List<Vehiculo> getVehiculos() {
		return vehiculos;
	}

	public void setVehiculos(List<Vehiculo> vehiculos) {
		this.vehiculos = vehiculos;
	}

	@Column(name = "nombre_ruta", length = 100, nullable = false)
    private String nombreRuta;

    @Column(name = "origen", length = 100, nullable = false)
    private String origen;

    @Column(name = "destino", length = 100, nullable = false)
    private String destino;

    // Relación Uno a Muchos con Vehiculo (1:N)
    @OneToMany(mappedBy = "ruta")
    private List<Vehiculo> vehiculos;
    
    // IMPORTANTE: Generar Getters y Setters
}