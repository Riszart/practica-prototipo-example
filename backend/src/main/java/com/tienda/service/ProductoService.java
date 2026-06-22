package com.tienda.service;

import com.tienda.model.Producto;
import com.tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Indica que esta clase pertenece a la capa de servicio de Spring
@Service
public class ProductoService {

    // Inyecta automáticamente una instancia de ProductoRepository
    @Autowired
    private ProductoRepository repo;

    // Método para obtener todos los productos registrados
    public List<Producto> listar() {
        // Llama al método findAll() del repositorio
        return repo.findAll();
    }

    // Método para guardar un nuevo producto o actualizar uno existente
    public Producto guardar(Producto p) {
        // Guarda el producto en la base de datos
        return repo.save(p);
    }

    // Método para buscar un producto por su ID
    public Producto obtener(Long id) {
        // Busca el producto y devuelve null si no existe
        return repo.findById(id).orElse(null);
    }

    // Método para eliminar un producto por su ID
    public void eliminar(Long id) {
        // Elimina el registro de la base de datos
        repo.deleteById(id);
    }

}