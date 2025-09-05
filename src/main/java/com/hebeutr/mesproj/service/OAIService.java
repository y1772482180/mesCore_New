package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.*;
import com.hebeutr.mesproj.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OAIService {
    @Autowired
    OAIMapper oaiMapper;
    @Autowired
    ItemMapper itemMapper;
    @Autowired
    ItemService itemService;
    @Autowired
    TransportMapper transportMapper;
    @Autowired
    EquipmentMapper equipmentMapper;

    public Result getAllOAI(){
        List<OAI> oais = oaiMapper.getAllOAI();
        if(oais != null){
            return Result.success(oais);
        }
        else{
            return Result.error("Not found oia");
        }
    }
    public Result getOAIById(int oai_id){
        OAI oai = oaiMapper.getOAIById(oai_id);
        if(oai != null){
            return Result.success(oai);
        }
        else{
            return Result.error("Not found oia");
        }
    }
    public Result getOAIByGroup(int oai_locationid,int oai_lotype){//改成根据类型和id查
        List<OAI> oais = oaiMapper.getOAIByGroup(oai_locationid,oai_lotype);
        if(oais != null && !oais.isEmpty()){
            return Result.success(oais);
        }
        else{
            return Result.error("Not found oia");
        }
    }
    public Result getOAIByManagerId(int managerid){
        List<OAI> oais = oaiMapper.getOAIByManagerId(managerid);
        if(oais != null && !oais.isEmpty()){
            return Result.success(oais);
        }
        else{
            return Result.error("Not found oia");
        }
    }

    public Result insertOAI(OAI oai){
        try{
            int result = oaiMapper.insertOAI(oai);
            if(result> 0){
                return Result.success("Insert success");
            }
            else{
                return Result.error("Insert failed");
            }
        } catch (Exception e){
            return Result.error("An error occurred while inserting OAI"+e.getMessage());
        }
    }

    public Result updateOAI(OAI oai){
        if(oai.getOai_status().equals("未完成") && oaiMapper.getOAIById(oai.getOai_id()).getOai_status().equals("已完成")){
            return Result.error("OAI cannot be updated because it has been completed");
        }
        if(oai.getOai_status().equals("已完成") && oaiMapper.getOAIById(oai.getOai_id()).getOai_status().equals("未完成")){
            if(oai.getOai_type()==2 && oai.getOai_lotype()==1) {
                Item itemin = itemMapper.getItemByItemId(oai.getOai_itemid());
                if (itemin == null) {
                    return Result.error("Item not found");
                } else {
                    itemin.setItem_num(itemin.getItem_num() + oai.getOai_itemnum());
                    itemMapper.updateItem(itemin);
                }
            }
            else if(oai.getOai_type()==1 && oai.getOai_lotype()==1){
                Item itemout =itemMapper.getItemByItemId(oai.getOai_itemid());
                itemout.setItem_num(itemout.getItem_num()-oai.getOai_itemnum());
                itemService.updateItem(itemout);
                }
            else if(oai.getOai_type()==2 && oai.getOai_lotype()==2){
            }
            else if(oai.getOai_type()==1 && oai.getOai_lotype()==2){
                Item itemin =itemMapper.getItemByItemId(oai.getOai_itemid());
                if(itemin.getItem_type()==1){
                    for(int i=0;i<oai.getOai_itemnum();i++){
                        Equipment equipment = new Equipment();
                        equipment.setEquipment_name(itemin.getItem_name());
                        equipmentMapper.insertEquipment(equipment);
                    }
                }
            }
        }
        try{
            int result = oaiMapper.updateOAI(oai);
            if(result> 0){
                return Result.success("Update success");
            }
            else{
                return Result.error("Update failed");
            }
        } catch (Exception e){
            return Result.error("An error occurred while updating OAI"+e.getMessage());
        }
    }
    public Result deleteOAI(int oai_id) {
        try {
            int result = oaiMapper.deleteOAI(oai_id);

            if (result > 0) {
                return Result.success("Delete success");
            } else {
                return Result.error("Delete failed");
            }
        } catch (Exception e) {
            return Result.error("An error occurred while deleting OAI" + e.getMessage());
        }
    }
}
