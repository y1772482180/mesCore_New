package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.OAI;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Storehouse;
import com.hebeutr.mesproj.service.OAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class OAIController {
    @Autowired
    OAIService oaiService;

    @GetMapping("/logisticsteam/{logisticsteam_id}/getOAIById/{oai_id}")
    public Result getOAIById(@PathVariable int oai_id) {
        return oaiService.getOAIById(oai_id);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getAllOAI")
    public Result getAllOAI() {
        return oaiService.getAllOAI();
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getOAIByGroup/{oai_locationid}/{oai_lotype}")
    public Result getOAIByGroup(@PathVariable int oai_locationid, @PathVariable int oai_lotype) {
        return oaiService.getOAIByGroup(oai_locationid, oai_lotype);
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getOAIByManagerId/{managerid}")
    public Result getOAIByManagerId(@PathVariable int managerid) {
        return oaiService.getOAIByManagerId(managerid);
    }
    @PostMapping("/logisticsteam/{logisticsteam_id}/insertOAI/")
    public Result intsertOAI(@RequestBody OAI oai) {
        return oaiService.insertOAI(oai);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateOAI/")
    public Result updateOAI(@RequestBody OAI oai) {
        return oaiService.updateOAI(oai);
    }
    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteOAI/{oai_id}")
    public Result deleteOAI(@PathVariable int oai_id) {
        return oaiService.deleteOAI(oai_id);
    }
}
