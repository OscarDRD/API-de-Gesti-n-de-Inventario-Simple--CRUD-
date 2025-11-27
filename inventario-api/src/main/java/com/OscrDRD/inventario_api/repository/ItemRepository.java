package com.OscrDRD.inventario_api.repository;

import com.OscrDRD.inventario_api.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    
    // Buscar items por nombre (contiene)
    List<Item> findByNombreContainingIgnoreCase(String nombre);
    
    // Buscar items con cantidad menor a un valor
    List<Item> findByCantidadLessThan(Integer cantidad);
    
    // Buscar items con stock disponible
    List<Item> findByCantidadGreaterThan(Integer cantidad);
}
