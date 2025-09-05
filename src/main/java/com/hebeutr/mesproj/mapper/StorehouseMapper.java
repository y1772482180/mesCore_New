package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Storehouse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StorehouseMapper {
    @Select("select * from STOREHOUSE where storehouse_id = #{storehouse_id}")
    public Storehouse getStorehouseById(int storehouse_id);
    //根据id获取仓库信息
    @Select("select * from STOREHOUSE ")
    public List<Storehouse> getAllStorehouse();
    //获取所有仓库信息

    @Insert("INSERT INTO STOREHOUSE (storehouse_id, storehouse_name, storehouse_address, storehouse_capacity, storehouse_type, storehouse_desc, storehouse_status, storehouse_groupid) " +
            "VALUES (#{storehouse_id}, #{storehouse_name}, #{storehouse_address}, #{storehouse_capacity}, #{storehouse_type}, #{storehouse_desc}, #{storehouse_status}, #{storehouse_groupid})")
    public int addStorehouse(Storehouse storehouse);

    @Update("UPDATE STOREHOUSE " +
            "SET storehouse_name=#{storehouse_name}, " +
            "storehouse_address=#{storehouse_address}, " +
            "storehouse_capacity=#{storehouse_capacity}, " +
            "storehouse_type=#{storehouse_type}, " +
            "storehouse_desc=#{storehouse_desc}, " +
            "storehouse_status=#{storehouse_status}, " +
            "storehouse_groupid=#{storehouse_groupid} " +
            "WHERE storehouse_id=#{storehouse_id}")
    public int updateStorehouse(Storehouse storehouse);

    @Delete("DELETE FROM STOREHOUSE WHERE storehouse_id=#{storehouse_id}")
    public int deleteStorehouse(int storehouse_id);
}
