package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Supplier;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SupplierMapper {

    @Select("SELECT * FROM supplier WHERE supplier_id = #{supplier_id}")
    public Supplier getSupplierById(int supplier_id);

    @Select("SELECT * FROM supplier")
    public List<Supplier> getAllSupplier();

    @Insert("INSERT INTO supplier (supplier_id, supplier_name, supplier_address, supplier_phone, supplier_email, supplier_desc) " +
            "VALUES (#{supplier_id}, #{supplier_name}, #{supplier_address}, #{supplier_phone}, #{supplier_email}, #{supplier_desc})")
    public int insertSupplier(Supplier supplier);

    @Update("UPDATE supplier SET supplier_name=#{supplier_name}, supplier_address=#{supplier_address}, supplier_phone=#{supplier_phone}, supplier_email=#{supplier_email}, supplier_desc=#{supplier_desc} WHERE supplier_id=#{supplier_id}")
    public int updateSupplier(Supplier supplier);

    @Delete("DELETE FROM supplier WHERE supplier_id=#{supplier_id}")
    public int deleteSupplier(int supplier_id);
}
