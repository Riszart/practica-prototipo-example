package com.tienda.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Indica que esta clase representa una tabla en la base de datos
@Entity
public class Producto {

    // Define el atributo id como clave primaria de la tabla
    @Id

    // Configura la generación automática del ID utilizando autoincremento
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del producto
    private String nombre;

    // Precio del producto
    private double precio;

    // Cantidad disponible en inventario
    private int stock;

    // Constructor vacío requerido por JPA para crear objetos automáticamente
    public Producto() {
    }

    // Constructor con parámetros para inicializar todos los atributos
    public Producto(Long id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Devuelve el valor del atributo id
    public Long getId() {
        return id;
    }

    // Asigna un valor al atributo id
    public void setId(Long id) {
        this.id = id;
    }

    // Devuelve el nombre del producto
    public String getNombre() {
        return nombre;
    }

    // Asigna un valor al atributo nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve el precio del producto
    public double getPrecio() {
        return precio;
    }

    // Asigna un valor al atributo precio
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Devuelve la cantidad disponible en stock
    public int getStock() {
        return stock;
    }

    // Asigna un valor al atributo stock
    public void setStock(int stock) {
        this.stock = stock;
    }
}