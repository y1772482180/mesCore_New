package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.ProjectGroup;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProjectGroupMapper {



        // 插入一个新的项目组
        @Insert("INSERT INTO projectGroups(project_group_name, project_group_description, " +
                "up_project_group_id, status, project_id) " +
                "VALUES(#{project_group_name}, #{project_group_description}, " +
                "#{up_project_group_id}, #{status}, #{project_id})")
        @Options(useGeneratedKeys = true, keyProperty = "project_group_id")
        int insertProjectGroup(ProjectGroup projectGroup);

        // 更新现有项目组的信息
        @Update("UPDATE projectGroups SET project_group_name=#{project_group_name}, " +
                "project_group_description=#{project_group_description}, " +
                "up_project_group_id=#{up_project_group_id}, " +
                "status=#{status}, " +
                "project_id=#{project_id} " +
                "WHERE project_group_id=#{project_group_id}")
        void updateProjectGroup(ProjectGroup projectGroup);

        // 删除项目组
        @Delete("DELETE FROM projectGroups WHERE project_group_id=#{projectGroupId}")
        void deleteProjectGroup(int projectGroupId);

        // 根据ID获取项目组
        @Select("SELECT * FROM projectGroups WHERE project_group_id=#{projectGroupId}")
        ProjectGroup getProjectGroupById(int projectGroupId);

        @Select("SELECT * FROM projectGroups WHERE UP_PROJECT_GROUP_ID = #{projectGroupId}")
        List<ProjectGroup> getDownProjectGroupById(int projectGroupId);

        // 获取所有项目组
        @Select("SELECT * FROM projectGroups")
        List<ProjectGroup> getAllProjectGroups();

        // 根据项目ID获取项目组列表
        @Select("SELECT * FROM projectGroups WHERE project_id=#{projectId}")
        List<ProjectGroup> getProjectGroupsByProjectId(int projectId);
}

