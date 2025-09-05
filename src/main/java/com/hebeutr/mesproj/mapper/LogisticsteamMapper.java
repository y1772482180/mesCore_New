package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Logisticsteam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LogisticsteamMapper {
    @Select("SELECT * FROM logisticsteam WHERE logisticsteam_id = #{logisticsteam_id}") // 根据id查询物流团队
    public Logisticsteam getLogisticsteamById(int logisticsteam_id);

    @Select("SELECT * FROM logisticsteam WHERE logisticsteam_name = #{logisticsteam_name}") // 根据名称查询物流团队
    public Logisticsteam getLogisticsteamByName(String logisticsteam_name);

    @Select("SELECT * FROM logisticsteam") // 查询所有物流团队
    public List<Logisticsteam> getAllLogisticsteam();

    @Select("SELECT logisticsteam_type FROM logisticsteam WHERE logisticsteam_id = #{logisticsteam_id}") // 根据类型查询物流团队
    public int getLogisticsteamTypeById(int logisticsteam_id); // 根据id查询物流团队类型

    @Select("SELECT * FROM logisticsteam WHERE logisticsteam_type = #{logisticsteam_type}") // 根据类型查询物流团队
    public List<Logisticsteam> getLogisticsteamByType(int logisticsteam_type);

    @Insert("INSERT INTO logisticsteam (logisticsteam_id, logisticsteam_name, logisticsteam_type, logisticsteam_desc) " +
            "VALUES (#{logisticsteam_id}, #{logisticsteam_name}, #{logisticsteam_type}, #{logisticsteam_desc})")
    public int insertLogisticsteam(Logisticsteam logisticsteam);

    @Update("UPDATE logisticsteam " +
            "SET logisticsteam_name=#{logisticsteam_name}, " +
            "logisticsteam_type=#{logisticsteam_type}, " +
            "logisticsteam_desc=#{logisticsteam_desc} " +
            "WHERE logisticsteam_id=#{logisticsteam_id}")
    public int updateLogisticsteam(Logisticsteam logisticsteam);

    @Delete("DELETE FROM logisticsteam WHERE logisticsteam_id=#{logisticsteam_id}")
    public int deleteLogisticsteam(int logisticsteam_id);
}
