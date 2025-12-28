package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import java.util.List;

public interface WarehouseService {
    Warehouse addWarehouse(Warehouse warehouse);
    List<Warehouse> getAllWarehouses();
    Warehouse getWarehouseById(Long id);
    Warehouse updateWarehouse(Long id, Warehouse warehouse);
    List<Warehouse> getByLocation(String location);
    List<Warehouse> getByLocationAndName(String location, String name);
}
