package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.Transport;
import org.apache.ibatis.annotations.*;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface TransportMapper {
    // 插入一条新的运输记录
    @Insert("INSERT INTO transport(from_id, to_id, from_type, to_type, status, creater_id, " +
            "from_location, to_location, description, manager_id) " +
            "VALUES(#{fromId}, #{toId}, #{fromType}, #{toType}, #{status}, #{createrId}, " +
            "#{fromLocation}, #{toLocation}, #{description}, #{managerId})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    void insertTransport(Transport transport);

    // 根据ID获取运输记录
    @Select("SELECT * FROM transport WHERE id = #{id}")
    Transport selectTransportById(int id);

    // 更新运输记录
    @Update("UPDATE transport SET from_id=#{fromId}, to_id=#{toId}, from_type=#{fromType}, " +
            "to_type=#{toType}, status=#{status}, creater_id=#{createrId}, from_location=#{fromLocation}, " +
            "to_location=#{toLocation}, description=#{description}, manager_id=#{managerId} " +
            "WHERE id = #{id}")
    int updateTransport(Transport transport);

    // 删除运输记录
    @Delete("DELETE FROM transport WHERE id = #{id}")
    void deleteTransport(int id);

    // 获取所有运输记录
    @Select("SELECT * FROM transport")
    List<Transport> getAllTransports();
    // 根据状态获取运输记录
    @Select("SELECT * FROM transport WHERE status = #{status}")
    List<Transport> getTransportsByStatus(int status);

    // 根据组获取运输记录
    @Select("SELECT * FROM transport WHERE (FROM_ID = #{group} and FROM_TYPE =#{type}) or (to_id=#{group} and to_type=#{type})")
    List<Transport> getTransportsByGroup(int type ,int group);
    @Select("SELECT * FROM transport WHERE manager_id = #{managerId}")
    List<Transport> getTransportsByManagerId(int managerId);

}
