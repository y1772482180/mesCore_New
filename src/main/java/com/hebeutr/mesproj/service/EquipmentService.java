package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.EquipmentMapper;
import com.hebeutr.mesproj.mapper.ItemMapper;
import com.hebeutr.mesproj.model.Equipment;
import com.hebeutr.mesproj.model.Result;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {
    @Autowired
    private EquipmentMapper equipmentMapper;

    @Autowired
    private ItemMapper itemMapper;

    public Result getEquipmentById(int equipment_id) {
        Equipment equipment = equipmentMapper.getEquipmentById(equipment_id);
        if(equipment != null) {
            return Result.success(equipment);
        }
        return Result.error("Not found equipment");
    }
    public Result getAllEquipment(){
    List<Equipment> equipments = equipmentMapper.getAllEquipment();
        if(equipments != null && !equipments.isEmpty()) {
            return Result.success(equipments);
        }
        return Result.error("Not found equipment");
    }
    public Result getEquipmentByProcessGroupId(int equipment_craftteamid) {
        List<Equipment> equipments = equipmentMapper.getEquipmentByCraftteamId(equipment_craftteamid);
        if(equipments != null && !equipments.isEmpty()) {
            return Result.success(equipments);
        }
        return Result.error("Not found equipment");
    }
    public Result getEquipmentByProlineId(int equipment_prolineid) {
        List<Equipment> equipments = equipmentMapper.getEquipmentByProlineeId(equipment_prolineid);
        if(equipments != null && !equipments.isEmpty()) {
            return Result.success(equipments);
        }
        return Result.error("Not found equipment");
    }
    public Result insertEquipment(Equipment equipment) {
        try {
            int result = equipmentMapper.insertEquipment(equipment);
            if(result > 0) {
                return Result.success("Insert equipment success");
            }
            else {
                return Result.error("Insert equipment failed");
            }
        }catch (Exception e) {
            return Result.error("Insert equipment failed"+e.getMessage());
        }
    }

    public Result updateEquipment(Equipment equipment) {
        try {
            int result = equipmentMapper.updateEquipment(equipment);
            if(result > 0) {
                return Result.success("Update equipment success");
            }
            else {
                return Result.error("Update equipment failed");
            }
        }catch (Exception e) {
            return Result.error("Update equipment failed"+e.getMessage());
        }
    }
    public Result deleteEquipment(int equipment_id) {
        try {
            int result = equipmentMapper.deleteEquipment(equipment_id);
            if(result > 0) {
                return Result.success("Delete equipment success");
            }
            else {
                return Result.error("Delete equipment failed");
            }
        }catch (Exception e) {
            return Result.error("Delete equipment failed"+e.getMessage());
        }
    }
}
