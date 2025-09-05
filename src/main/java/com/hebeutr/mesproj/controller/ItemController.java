package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.Item;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ItemController {
    @Autowired
    private ItemService itemService;
    /*
    /getItem/*

     */
    @GetMapping("/logisticsteam/{logisticsteam_id}/getItemById/{item_id}")
    public Result getItemById(@PathVariable int item_id) {
        return itemService.getItemByID(item_id);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getItemByStoreHouseId/{item_storehouseid}")
    public Result getItemByStoreHouseId(@PathVariable int item_storehouseid) {
        return itemService.getItemByStorehouseId(item_storehouseid);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getItemByName/")
    public Result getItemByName(@RequestParam("item_name") String item_name) {
        return itemService.getItemByItemName(item_name);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getALLItem/")
    public Result getAllItem() {
        return itemService.getAllItem();
    }
    @PostMapping("/logisticsteam/{logisticsteam_id}/insertItem/")
    public Result insertItem(@RequestBody Item item) {
        return itemService.insertItem(item);
    }
    @PutMapping("/logisticsteam/{logisticsteam_id}/updateItem/")
    public Result updateItem(@RequestBody Item item) {
        return itemService.updateItem(item);
    }
    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteItem/{item_id}")
    public Result deleteItem(@PathVariable int item_id) {
        return itemService.deleteItem(item_id);
    }
}
