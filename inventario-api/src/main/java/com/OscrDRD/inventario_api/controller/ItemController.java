package com.OscrDRD.inventario_api.controller;

import com.OscrDRD.inventario_api.model.Item;
import com.OscrDRD.inventario_api.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {
    
    private final ItemService itemService;
    
    @GetMapping
    public ResponseEntity<List<Item>> obtenerTodos() {
        return ResponseEntity.ok(itemService.obtenerTodos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Item> obtenerPorId(@PathVariable Long id) {
        return itemService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Item> crear(@Valid @RequestBody Item item) {
        Item nuevoItem = itemService.crear(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoItem);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Item> actualizar(@PathVariable Long id, @Valid @RequestBody Item item) {
        try {
            Item itemActualizado = itemService.actualizar(id, item);
            return ResponseEntity.ok(itemActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            itemService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<Item>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(itemService.buscarPorNombre(nombre));
    }
    
    @GetMapping("/bajo-stock")
    public ResponseEntity<List<Item>> obtenerBajoStock(@RequestParam(defaultValue = "10") Integer cantidad) {
        return ResponseEntity.ok(itemService.obtenerItemsConBajoStock(cantidad));
    }
}
