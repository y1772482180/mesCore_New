package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.StorehouseMapper;
import com.hebeutr.mesproj.model.Item;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Storehouse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StorehouseService {

    @Autowired
    StorehouseMapper storehouseMapper;

    public Result getStorehouseById(int storehouose_id){
        Storehouse storehouse = storehouseMapper.getStorehouseById(storehouose_id);
        if(storehouse != null){
            return Result.success(storehouse);
        }
        return Result.error("仓库不存在");
    }

    public Result getAllStorehouses(){
        List<Storehouse> storehouses = storehouseMapper.getAllStorehouse();
        if(storehouses != null && !storehouses.isEmpty()){
            return Result.success(storehouses);
        }
        return Result.error("not found storehouse");
    }
    public Result insertStorehouse(Storehouse storehouse){
        try {
            int result = storehouseMapper.addStorehouse(storehouse);
            if (result > 0) {
                return Result.success("storehouse inserted successfully");
            } else {
                return Result.error("Failed to insert storehouse");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while inserting storehouse " + e.getMessage());
        }
    }
    public Result deleteStorehouse(int storehouose_id){
        try {
            int result = storehouseMapper.deleteStorehouse(storehouose_id);
            if (result > 0) {
                return Result.success("Storehouse deleted successfully");
            } else {
                return Result.error("Failed to delete Storehouse");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while deleting Storehouse: " + e.getMessage());
        }
    }
    public Result updateStorehouse(Storehouse storehouse){
        try {
            int result = storehouseMapper.updateStorehouse(storehouse);
            if (result > 0) {
                return Result.success("Storehouse updated successfully");
            } else {
                return Result.error("Failed to update Storehouse");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while updating Storehouse: " + e.getMessage());
        }
    }
}
