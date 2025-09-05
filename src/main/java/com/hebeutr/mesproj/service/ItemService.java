package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.ItemMapper;
import com.hebeutr.mesproj.model.Item;
import com.hebeutr.mesproj.model.Member;
import com.hebeutr.mesproj.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    ItemMapper itemMapper;//注入mapper

    public Result getItemByID(int item_id) {
        Item item = itemMapper.getItemByItemId(item_id);
        if(item != null) {
            return Result.success(item);
        }
        return Result.error("No Found");
    }
    public Result getAllItem(){
        List<Item> items = itemMapper.getAllItem();
        if(items != null &&!items.isEmpty()) {
            return Result.success(items);
        }
        return Result.error("No Found");
    }

    public Result getItemByStorehouseId(int item_StorehouseId) {
        List<Item> items = itemMapper.getItemByStorehouseId(item_StorehouseId);
        if(items != null &&!items.isEmpty()) {
            return Result.success(items);
        }
        else return Result.error("No Found");
    }
    public Result getItemByItemName(String item_name) {
        List<Item> items = itemMapper.getItemByName(item_name);
        if(items != null&&!items.isEmpty()) {
            return Result.success(items);
        }
        else return Result.error("No Found");
    }
    public Result insertItem(Item item) {
        try {
            int result = itemMapper.addItem(item);
            if (result > 0) {
                return Result.success("Item inserted successfully");
            } else {
                return Result.error("Failed to insert Item");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while inserting Item: " + e.getMessage());
        }
    }
    public Result deleteItem(int item_id) {
        if(itemMapper.getItemByItemId(item_id).getItem_num()>0) {
            return Result.error("Item is not empty");
        }
        try {
            int result = itemMapper.deleteItem(item_id);
            if (result > 0) {
                return Result.success("Item deleted successfully");
            } else {
                return Result.error("Failed to delete Item");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while deleting Item: " + e.getMessage());
        }
    }
    public Result updateItem(Item item) {
        try {
            int result = itemMapper.updateItem(item);
            if (result > 0) {
                return Result.success("Item updated successfully");
            } else {
                return Result.error("Failed to update Item");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while updating Item: " + e.getMessage());
        }
    }
}
