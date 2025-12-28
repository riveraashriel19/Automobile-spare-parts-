package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService service;

    public WarehouseController(WarehouseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Warehouse> add(@RequestBody Warehouse w) {
        return new ResponseEntity<>(service.addWarehouse(w), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAll() {
        return ResponseEntity.ok(service.getAllWarehouses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getWarehouseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> update(@PathVariable Long id, @RequestBody Warehouse w) {
        return ResponseEntity.ok(service.updateWarehouse(id, w));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> getByLocation(@PathVariable String location) {
        List<Warehouse> list = service.getByLocation(location);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No warehouses found at location: " + location);
        }
        return ResponseEntity.ok(list);
    }


    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {
        return ResponseEntity.ok(service.getByLocationAndName(location, name));
    }
}
