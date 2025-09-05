package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Maintenance;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MaintenanceMapper {

    @Select("select * from maintenance where id=#{maintenanceId}")
    public Maintenance getMaintenanceById(int maintenanceId);
    @Select("select * from maintenance where process_group_id=#{processGroupId}")
    public List<Maintenance> getMaintenanceByProcessGroupId(int processGroupId);

    @Select("select * from maintenance ")
    public List<Maintenance> getAllMaintenance();

    @Insert("insert into maintenance (EQUIPMENT_ID, STATUS, DESCRIPTION, START_TIME, END_TIME, WORKER_ID, PROCESS_GROUP_ID) " +
            "VALUES(#{equipment_id}, #{status}, #{description}, #{start_time}, #{end_time}, #{worker_id}, #{processGroup_id}) ")
    public int insertMaintenance(Maintenance maintenance);

    @Update("update maintenance " +
            "set EQUIPMENT_ID=#{equipment_id}, " +
            "STATUS=#{status}, " +
            "DESCRIPTION=#{description}, " +
            "START_TIME=#{start_time}, " +
            "END_TIME=#{end_time}, " +
            "WORKER_ID=#{worker_id}, " +
            "PROCESS_GROUP_ID=#{processGroup_id} " +
            "where id=#{id}")
    public int updateMaintenance(Maintenance maintenance);

    @Delete("delete from maintenance where id=#{maintenanceId}")
    public int deleteMaintenance(int maintenanceId);
}