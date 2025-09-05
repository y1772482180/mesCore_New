package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.Equipment;
import com.hebeutr.mesproj.model.Maintenance;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Storehouse;
import com.hebeutr.mesproj.service.EquipmentService;
import com.hebeutr.mesproj.service.MaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/processGroup")
public class EquipmentController {
    @Autowired
    private EquipmentService equipmentservice;

    @GetMapping("/{processGroupId}/getEquipmentById/{equipment_id}")
    public Result getEquipmentById(@PathVariable int equipment_id) {
        return equipmentservice.getEquipmentById(equipment_id);
    }
    @GetMapping("/{processGroupId}/getAllEquipment")
    public Result getAllEquipment() {
        return equipmentservice.getAllEquipment();
    }
    @GetMapping("/{processGroupId}/getEquipmentByprocessGroupId")
    public Result getEquipmentByCraftsteamId(@PathVariable int processGroupId) {
        return equipmentservice.getEquipmentByProcessGroupId(processGroupId);
    }
    //@GetMapping("/{processGroupId}/getEquipmentByProlineId/{proline_id}")
    //public Result getEquipmentByProlineId(@PathVariable int proline_id) {
    //    return equipmentservice.getEquipmentByProlineId(proline_id);
   // }
    @PostMapping("/{processGroupId}/insertEquipment/")
    public Result insertEquipment(@RequestBody Equipment equipment) {
        return equipmentservice.insertEquipment(equipment);
    }
    @PutMapping("/{processGroupId}/updateEquipment/")
    public Result updateEquipment(@RequestBody Equipment equipment) {
        return equipmentservice.updateEquipment(equipment);
    }
    @DeleteMapping("/{processGroupId}/deleteEquipment/{equipment_id}")
    public Result deleteEquipment(@PathVariable int equipment_id) {
        return equipmentservice.deleteEquipment(equipment_id);
    }

    //维修任务
    @Autowired
    private MaintenanceService maintenanceservice;

    @GetMapping("/{processGroupId}/getAllMaintenance")
    public Result getAllMaintenance() {
        return maintenanceservice.getAllMaintenance();
    }
    @GetMapping("/{processGroupId}/getMaintenanceById/{maintenance_id}")
    public Result getmaintenanceById(@PathVariable int maintenance_id) {
        return maintenanceservice.getMaintenanceById(maintenance_id);
    }
    @GetMapping("/{processGroupId}/getMaintenanceByProcessGroupId")
    public Result getMaintenanceByProcessGroupId(@PathVariable int processGrooupId){
        return maintenanceservice.getMaintenanceByProcessGroupId(processGrooupId);
    }
    @PostMapping("/{processGroupId}/addMaintenance")
    public Result createMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceservice.createMaintenance(maintenance);
    }
    @PutMapping("/{processGroupId}/updateMaintenance")
    public Result updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceservice.updateMaintenance(maintenance);
    }
    @DeleteMapping("/{processGroupId}/deleteMaintenance/{maintenance_id}")
    public Result deleteMaintenance(@PathVariable int maintenance_id) {
        return maintenanceservice.deleteMaintenance(maintenance_id);
    }

}
