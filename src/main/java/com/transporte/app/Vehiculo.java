package com.transporte.app;

import javax.persistence.*;

@Entity
@Table(name = "vehiculos_transporte")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tipo; 
    private String marca; 
    private String placa;
    private int capacidadPasajeros;

    public Vehiculo() {}

    public Vehiculo(String tipo, String marca, String placa, int capacidadPasajeros) {
        this.tipo = tipo;
        this.marca = marca;
        this.placa = placa;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public Long getId() { return id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public int getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setCapacidadPasajeros(int capacidad) { this.capacidadPasajeros = capacidad; }
}