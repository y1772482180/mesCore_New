package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Storehouse;
import com.hebeutr.mesproj.model.Supplier;
import com.hebeutr.mesproj.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SupplierCintriller {
    @Autowired
    private SupplierService supplierService;
    @GetMapping("/logisticsteam/{logisticsteam_id}/getALlSupplier")
    public Result getAllSupplier() {
        return supplierService.getAllSupplier();
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getSupplierById/{supplier_id}")
    public Result getSupplierById(@PathVariable int supplier_id) {
        return supplierService.getSupplierById(supplier_id);
    }
    @PostMapping("/logisticsteam/{logisticsteam_id}/insertSupplier/")
    public Result insertSupplier(@RequestBody Supplier supplier) {
        return supplierService.insertSupplier(supplier);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateSupplier/")
    public Result updateSupplier(@RequestBody Supplier supplier) {
        return supplierService.updateSupplier(supplier);
    }
    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteSupplier/{supplier_id}")
    public Result deleteSupplier(@PathVariable int supplier_id) {
        return supplierService.deleteSupplier(supplier_id);
    }
}
