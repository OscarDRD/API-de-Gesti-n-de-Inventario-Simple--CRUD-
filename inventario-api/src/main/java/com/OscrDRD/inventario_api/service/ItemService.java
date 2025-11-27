package com.OscrDRD.inventario_api.service;

import com.OscrDRD.inventario_api.model.Item;
import com.OscrDRD.inventario_api.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemService {
    
    private final ItemRepository itemRepository;
    
    @Transactional(readOnly = true)
    public List<Item> obtenerTodos() {
        return itemRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Item> obtenerPorId(Long id) {
        return itemRepository.findById(id);
    }
    
    @Transactional
    public Item crear(Item item) {
        return itemRepository.save(item);
    }
    
    @Transactional
    public Item actualizar(Long id, Item itemActualizado) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setNombre(itemActualizado.getNombre());
                    item.setDescripcion(itemActualizado.getDescripcion());
                    item.setCantidad(itemActualizado.getCantidad());
                    item.setPrecio(itemActualizado.getPrecio());
                    return itemRepository.save(item);
                })
                .orElseThrow(() -> new RuntimeException("Item no encontrado con id: " + id));
    }
    
    @Transactional
    public void eliminar(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Item no encontrado con id: " + id);
        }
        itemRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public List<Item> buscarPorNombre(String nombre) {
        return itemRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    @Transactional(readOnly = true)
    public List<Item> obtenerItemsConBajoStock(Integer cantidad) {
        return itemRepository.findByCantidadLessThan(cantidad);
    }
}
