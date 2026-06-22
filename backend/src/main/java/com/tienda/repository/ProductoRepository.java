package com.tienda.repository;

// Importa JpaRepository de Spring Data JPA
import com.tienda.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
// Define una interfaz llamada ProductoRepository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // No es necesario escribir código adicional.
    // JpaRepository proporciona automáticamente métodos CRUD:
    // save()       -> Guardar o actualizar registros
    // findById()   -> Buscar por ID
    // findAll()    -> Obtener todos los registros
    // deleteById() -> Eliminar por ID
    // count()      -> Contar registros
}