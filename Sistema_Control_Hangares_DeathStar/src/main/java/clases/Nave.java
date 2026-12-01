/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author DAM2P
 */

@Entity
@Table(name = "naves")
public class Nave {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;   

    @Column(name = "modelo", nullable = false, length = 50)
    private String modelo; 

    @Column(name = "capacidad", nullable = false)
    private int capacidad;   

    @Column(name = "estado", nullable = false)
    private String estado;  

    // Hibernate necesita un constructor vacio
    public Nave() {
    }

    public Nave(String nombre, String modelo, int capacidad, String estado) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.capacidad = capacidad;
        this.estado = estado;
    }

    // Getters y setters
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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Nave [id=" + id + ", nombre=" + nombre + ", modelo=" + modelo
                + ", capacidad=" + capacidad + ", estado=" + estado + "]";
    }
}