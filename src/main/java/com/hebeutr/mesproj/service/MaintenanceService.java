package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.MaintenanceMapper;
import com.hebeutr.mesproj.model.Maintenance;
import com.hebeutr.mesproj.model.Result;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceService {
    @Autowired
    MaintenanceMapper maintenanceMapper;

    public Result getAllMaintenance(){
        List<Maintenance> maintenances = maintenanceMapper.getAllMaintenance();
        if(maintenances != null && !maintenances.isEmpty()){
            return Result.success(maintenances);
        }
        else {
            return Result.error("没有找到维修项目");
        }
    }

    public Result getMaintenanceById(int id){
        Maintenance maintenance = maintenanceMapper.getMaintenanceById(id);
        if(maintenance != null){
            return Result.success(maintenance);
        }
        else {
            return Result.error("没有找到维修项目");
        }
    }

    public Result getMaintenanceByProcessGroupId(int processGroupId){
        List<Maintenance> maintenances = maintenanceMapper.getMaintenanceByProcessGroupId(processGroupId);
        if(maintenances != null && !maintenances.isEmpty()){
            return Result.success(maintenances);
        }
        else {
            return Result.error("没有找到维修项目");
        }
    }

    public Result createMaintenance(Maintenance maintenance){
        try {
            int result = maintenanceMapper.insertMaintenance(maintenance);
            if(result > 0){
                return Result.success("创建维修项目成功");
            }
            else {
                return Result.error("创建维修项目失败");
            }
        }catch (Exception e){
            return Result.error("创建维修项目失败：" + e.getMessage());
        }
    }

    public Result updateMaintenance(Maintenance maintenance){
        try {
            int result = maintenanceMapper.updateMaintenance(maintenance);
            if(result > 0){
                return Result.success("更新维修项目成功");
            }
            else {
                return Result.error("更新维修项目失败");
            }
        }catch (Exception e){
            return Result.error("更新维修项目失败：" + e.getMessage());
        }
    }
    public Result deleteMaintenance(int id){
        try {
            int result = maintenanceMapper.deleteMaintenance(id);
            if(result > 0){
                return Result.success("删除维修项目成功");
            }
            else {
                return Result.error("删除维修项目失败");
            }
        }catch (Exception e){
            return Result.error("删除维修项目失败：" + e.getMessage());
        }
    }
}
