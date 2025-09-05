package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.LogisticsteamMapper;
import com.hebeutr.mesproj.mapper.OAIMapper;
import com.hebeutr.mesproj.mapper.TransportMapper;
import com.hebeutr.mesproj.model.Logisticsteam;
import com.hebeutr.mesproj.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogisticsteamService {
    @Autowired
    LogisticsteamMapper logisticsteamMapper;
    @Autowired
    TransportMapper transportMapper;
    @Autowired
    OAIMapper oaiMapper;
    public Result getLogisticsteamById(int logisticsteam_id){
        Logisticsteam logisticsteam = logisticsteamMapper.getLogisticsteamById(logisticsteam_id);
        if(logisticsteam != null){
            return Result.success(logisticsteam);
        }
        else {
            return Result.error("NOT FOUND");
        }
    }

    public Result getALLLogisticsteam(){
        List<Logisticsteam> logisticsteams = logisticsteamMapper.getAllLogisticsteam();
        if(logisticsteams != null && !logisticsteams.isEmpty()){
            return Result.success(logisticsteams);
        }
        else {
            return Result.error("NOT FOUND");
        }
    }

    public Result insertLogisticsteam(Logisticsteam logisticsteam){
        if(!logisticsteamMapper.getLogisticsteamByType(1).isEmpty() && logisticsteam.getLogisticsteam_type()==1){
            return Result.error("核心物流团队只能有一个");
        }
        try{
            int result= logisticsteamMapper.insertLogisticsteam(logisticsteam);
            if(result > 0){
                return Result.success("Logisticsteam inserted successfully");
            }
            else {
                return Result.error("Failed to insert Logisticsteam");
            }
        }
        catch (Exception e){
            return Result.error("An error occurred while inserting Logisticsteam"+e.getMessage());
        }
    }
    public Result updateLogisticsteam(Logisticsteam logisticsteam){
        if(logisticsteamMapper.getLogisticsteamTypeById(logisticsteam.getLogisticsteam_id())==logisticsteam.getLogisticsteam_type()) {//如果类型没有改变

            try {
                int result = logisticsteamMapper.updateLogisticsteam(logisticsteam);
                if (result > 0) {
                    return Result.success("Logisticsteam updated successfully");
                } else {
                    return Result.error("Failed to update Logisticsteam");
                }
            } catch (Exception e) {
                return Result.error("An error occurred while updating Logisticsteam" + e.getMessage());
            }
        }
        else {
            return Result.error("Logisticsteam type cannot be changed");//如果类型改变了
        }
    }
    public Result deleteLogisticsteam(int logisticsteamId){
        if(!oaiMapper.getOAIByGroup(logisticsteamId,1).isEmpty()){
            return Result.error("Logisticsteam has associated OAI and cannot be deleted");//如果有关联的OAI
        }
        try{
            int result= logisticsteamMapper.deleteLogisticsteam(logisticsteamId);
            if(result > 0){
                return Result.success("Logisticsteam deleted successfully");
            }
            else {
            return Result.error("Failed to delete Logisticsteam");
            }
        } catch (Exception e){
            return Result.error("An error occurred while deleting Logisticsteam"+e.getMessage());
        }
    }
}
