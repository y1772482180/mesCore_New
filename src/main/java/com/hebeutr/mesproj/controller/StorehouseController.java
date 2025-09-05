package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Storehouse;
import com.hebeutr.mesproj.service.StorehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StorehouseController {

    @Autowired
    private StorehouseService storehouseService;
    @GetMapping("/logisticsteam/{logisticsteam_id}/getStoreHouseById/{storehouse_id}")
    public Result getStorehouseById(@PathVariable int storehouse_id) {
        return storehouseService.getStorehouseById(storehouse_id);
    }

    @GetMapping("/logisticsteam/{logisticsteam_id}/getAllStorehouses")
    public Result getAllStorehouses() {
        return storehouseService.getAllStorehouses();
    }
    @PostMapping("/logisticsteam/{logisticsteam_id}/insertStoreHouse/")
    public Result insertStorehouse(@RequestBody Storehouse storehouse) {
        return storehouseService.insertStorehouse(storehouse);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateStoreHouse")
    public Result updateStorehouse(@RequestBody Storehouse storehouse) {
        return storehouseService.updateStorehouse(storehouse);
    }

    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteStoreHouse/{storehouse_id}")
    public Result deleteStorehouse(@PathVariable int storehouse_id) {
        return storehouseService.deleteStorehouse(storehouse_id);
    }

    //
}
