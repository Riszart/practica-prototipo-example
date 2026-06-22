package com.tienda.controller;

import com.tienda.model.Producto;
import com.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")

// Indica que esta clase es un controlador REST
@RestController

// Define la URL base para todos los endpoints del controlador
@RequestMapping("/api/productos")
public class ProductoController {

    // Inyección automática del servicio
    @Autowired
    private ProductoService service;

    // Endpoint GET: http://localhost:8080/api/productos
    // Devuelve la lista de productos
    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    // Endpoint POST: http://localhost:8080/api/productos
    // Permite registrar un nuevo producto
    @PostMapping
    public ResponseEntity<Producto> guardar(@RequestBody Producto producto) {

        // Guarda el producto y devuelve código HTTP 201 (Created)
        return ResponseEntity.status(201).body(service.guardar(producto));
    }

    // Endpoint GET: http://localhost:8080/api/productos/{id}
    // Busca un producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {

        // Busca el producto
        Producto p = service.obtener(id);

        // Si no existe devuelve HTTP 404
        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        // Si existe devuelve HTTP 200 con el producto
        return ResponseEntity.ok(p);
    }

    // Endpoint PUT: http://localhost:8080/api/productos/{id}
    // Actualiza un producto existente
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @RequestBody Producto p) {

        // Busca el producto existente
        Producto existente = service.obtener(id);

        // Si no existe devuelve HTTP 404
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }

        // Actualiza los datos
        existente.setNombre(p.getNombre());
        existente.setPrecio(p.getPrecio());
        existente.setStock(p.getStock());

        // Guarda los cambios y devuelve HTTP 200
        return ResponseEntity.ok(service.guardar(existente));
    }

    // Endpoint DELETE: http://localhost:8080/api/productos/{id}
    // Elimina un producto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        // Busca el producto
        Producto p = service.obtener(id);

        // Si no existe devuelve HTTP 404
        if (p == null) {
            return ResponseEntity.notFound().build();
        }

        // Elimina el producto
        service.eliminar(id);

        // Devuelve HTTP 204 (No Content)
        return ResponseEntity.noContent().build();
    }
}