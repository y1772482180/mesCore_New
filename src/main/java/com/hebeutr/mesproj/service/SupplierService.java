package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.SupplierMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    @Autowired
    SupplierMapper supplierMapper;

    public Result getSupplierById(int supplier_id){
        Supplier supplier = supplierMapper.getSupplierById(supplier_id);
        if(supplier!= null){
            return Result.success(supplier);
        }
        return Result.error("Not found supplier");
    }
    public Result getAllSupplier(){
        List<Supplier> suppliers = supplierMapper.getAllSupplier();
        if(suppliers!= null && !suppliers.isEmpty()){
            return Result.success(suppliers);
        }
        return Result.error("Not found supplier");
    }

    public Result insertSupplier(Supplier supplier){
        try {
            int result = supplierMapper.insertSupplier(supplier);
            if(result >0){
                return Result.success("Insert success");
            }
            else{
                return Result.error("Insert fail");
            }

        } catch (Exception e){
            return Result.error("An error occurred while inserting supplier"+e.getMessage());
        }
    }
    public Result updateSupplier(Supplier supplier){
        try {
            int result = supplierMapper.updateSupplier(supplier);
            if(result >0){
                return Result.success("Update success");
            }
            else{
                return Result.error("Update fail");
            }
        }catch (Exception e){
            return Result.error("An error occurred while updating supplier"+e.getMessage());
        }
    }
    public Result deleteSupplier(int sipplier_id){
        try {
            int result = supplierMapper.deleteSupplier(sipplier_id);
            if(result >0){
                return Result.success("Delete success");
            }
            else{
                return Result.error("Delete fail");
            }
        }catch (Exception e){
            return Result.error("An error occurred while deleting supplier"+e.getMessage());
        }
    }
}
