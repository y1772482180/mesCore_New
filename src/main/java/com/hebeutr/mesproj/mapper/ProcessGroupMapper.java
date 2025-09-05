package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.ProcessGroup;
import com.hebeutr.mesproj.model.ProjectGroup;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProcessGroupMapper {
    // 插入一个新的工艺组
    @Insert("INSERT INTO processGroups(process_group_name, process_group_description, " +
            "up_process_group_id, status) " +
            "VALUES(#{process_group_name}, #{process_group_description}, " +
            "#{up_process_group_id}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "process_group_id")
    int insertProcessGroup(ProcessGroup processGroup);

    // 更新现有工艺组的信息
    @Update("UPDATE processGroups SET process_group_name=#{process_group_name}, " +
            "process_group_description=#{process_group_description}, " +
            "up_process_group_id=#{up_process_group_id}, " +
            "status=#{status}, " +
            "WHERE process_group_id=#{process_group_id}")
    void updateProcessGroup(ProcessGroup processGroup);

    // 删除工艺组
    @Delete("DELETE FROM processGroups WHERE process_group_id=#{processGroupId}")
    void deleteProcessGroup(int processGroupId);

    // 根据ID获取工艺组
    @Select("SELECT * FROM processGroups WHERE process_group_id=#{processGroupId}")
    ProcessGroup getProcessGroupById(int processGroupId);

    @Select("SELECT * FROM processGroups WHERE up_process_group_id = #{processGroupId}")
    List<ProcessGroup> getDownProcessGroupById(int processGroupId);

    // 获取所有工艺组
    @Select("SELECT * FROM processGroups")
    List<ProcessGroup> getAllProcessGroups();


}
