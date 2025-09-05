package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Equipment;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EquipmentMapper {

    @Select("select * from EQUIPMENT where equipment_id = #{equipment_id}")
    public Equipment getEquipmentById(int equipment_id);

    @Select("select * from EQUIPMENT where equipment_name = #{equipment_name}")
    public List<Equipment> getEquipmentByName(String equipment_name);
    @Select("select * from EQUIPMENT ")
    public List<Equipment> getAllEquipment();
    @Select("select * from EQUIPMENT where equipment_craftteamid = #{equipment_craftteamid}")
    public List<Equipment> getEquipmentByCraftteamId(int equipment_craftteamid);//根据工艺组id获取设备
    @Select("select * from EQUIPMENT where equipment_prolineid=#{equipment_prolineid}")
    public List<Equipment> getEquipmentByProlineeId(int equipment_prolineid);//根据生产线id获取设备

    @Insert("INSERT INTO EQUIPMENT (equipment_id, equipment_category, equipment_model, equipment_status, equipment_craftteamid, equipment_userid,equipment_name,equipment_prolineid) " +
            "VALUES (#{equipment_id}, #{equipment_category}, #{equipment_model}, #{equipment_status}, #{equipment_craftteamid}, #{equipment_userid}, #{equipment_name}, #{equipment_prolineid})")
    public int insertEquipment(Equipment equipment);

    @Update("UPDATE EQUIPMENT SET equipment_category=#{equipment_category}, equipment_model=#{equipment_model}, equipment_status=#{equipment_status}, equipment_craftteamid=#{equipment_craftteamid}, equipment_userid=#{equipment_userid}, equipment_name=#{equipment_name},equipment_prolineid=#{equipment_prolineid} WHERE equipment_id=#{equipment_id}")
    public int updateEquipment(Equipment equipment);

    @Delete("DELETE FROM EQUIPMENT WHERE equipment_id=#{equipment_id}")
    public int deleteEquipment(int equipment_id);

}
