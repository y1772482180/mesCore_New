package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.mapper.TransportMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Transport;
import com.hebeutr.mesproj.service.TransportService;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TransportController {
    @Autowired
    private TransportService transportService;

    //@GetMapping("/ProjectGroup/")
    //public Result getTransportByForm(@PathVariable int formId){
        //return transportService.getTransportByFrom(formId);
    //}
    @GetMapping("/logisticsteam/{logisticsteam_id}/getTransportRequest")//核心查看请求
    public Result getTransportRequest(){
        return transportService.getTransportsByStatus(1);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getTransportTask")//核心查看所有任务
    public Result getALLTransport(){
        return transportService.getAllTransports();
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getTransportByManagerId/{managerId}")
    public Result getTransportByManagerId(@PathVariable int managerId){
        return  transportService.getTransportsByManagerId(managerId);//根据负责组id查看任务
    }
    @PostMapping("/logisticsteam/{logisticsteam_id}/insertTransportTask")//核心添加任务
    public Result insertTransportTask(@RequestBody Transport transport){
        return transportService.createTransport(transport);
    }
    @PutMapping("/logisticsteam/{logisticsteam_id}/updateTransport")//运输组，采购组修改任务
    public Result updateTransportTask(@RequestBody Transport transport){
        return transportService.updateTransport(transport);
    }
    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteTransportTask/{transport_id}")//删除任务
    public Result deleteTransportTask(@PathVariable int transport_id){
        return transportService.deleteTransport(transport_id);
    }
}
