package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepo repo;

    public WarehouseServiceImpl(WarehouseRepo repo) {
        this.repo = repo;
    }

    public Warehouse addWarehouse(Warehouse warehouse) {
        return repo.save(warehouse);
    }

    public List<Warehouse> getAllWarehouses() {
        return repo.findAll();
    }

    public Warehouse getWarehouseById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse w = getWarehouseById(id);
        w.setName(warehouse.getName());
        w.setLocation(warehouse.getLocation());
        return repo.save(w);
    }

    public List<Warehouse> getByLocation(String location) {
        return repo.findByLocation(location);
    }

    public List<Warehouse> getByLocationAndName(String location, String name) {
        return repo.findByLocationAndName(location, name);
    }
}
