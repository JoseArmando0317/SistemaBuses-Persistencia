package com.transporte.app;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "vehiculo")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vehiculo", updatable = false, nullable = false)
    private Long id;

    @Column(name = "placa", length = 10, nullable = false, unique = true)
    private String placa;

    @Column(name = "capacidad_pasajeros", nullable = false)
    private Integer capacidadPasajeros;

    @Column(name = "tipo", length = 50, nullable = false)
    private String tipo;

    // Relación Muchos a Uno con Marca (N:1)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_marca", nullable = false)
    private Marca marca;

    // Relación Muchos a Uno con Ruta (N:1)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ruta")
    private Ruta ruta;

    // Relación Uno a Uno con Conductor (1:1)
    @OneToOne(mappedBy = "vehiculo", cascade = CascadeType.ALL)
    private Conductor conductor;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Integer getCapacidadPasajeros() {
		return capacidadPasajeros;
	}

	public void setCapacidadPasajeros(Integer capacidadPasajeros) {
		this.capacidadPasajeros = capacidadPasajeros;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Marca getMarca() {
		return marca;
	}

	public void setMarca(Marca marca) {
		this.marca = marca;
	}

	public Ruta getRuta() {
		return ruta;
	}

	public void setRuta(Ruta ruta) {
		this.ruta = ruta;
	}

	public Conductor getConductor() {
		return conductor;
	}

	public void setConductor(Conductor conductor) {
		this.conductor = conductor;
	}

	public List<Color> getColores() {
		return colores;
	}

	public void setColores(List<Color> colores) {
		this.colores = colores;
	}

	// Relación Muchos a Muchos con Color (N:M)
    @ManyToMany
    @JoinTable(
        name = "vehiculo_color",
        joinColumns = @JoinColumn(name = "id_vehiculo"),
        inverseJoinColumns = @JoinColumn(name = "id_color")
    )
    private List<Color> colores;
    
    // IMPORTANTE: Generar Getters y Setters
}