package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Project;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProjectMapper
{


    // 插入一个新的项目
    @Insert("INSERT INTO project(project_id, project_name, project_description, project_manager, " +
            "project_status, budget, project_file, project_from_id, project_to_id, begin_date, end_date, main_project_group_id) " +
            "VALUES(#{project_id}, #{project_name}, #{project_description}, #{project_manager}, " +
            "#{project_status}, #{budget}, #{project_file}, #{project_from_id}, #{project_to_id}, #{begin_date}, #{end_date}, #{main_project_group_id})")
    @Options(useGeneratedKeys = true, keyProperty = "project_id")
    int insertProject(Project project);

    // 更新现有项目的信息
    @Update("UPDATE project SET project_name=#{project_name}, project_description=#{project_description}, " +
            "project_manager=#{project_manager}, project_status=#{project_status}, budget=#{budget}, " +
            "project_file=#{project_file}, project_from_id=#{project_from_id}, project_to_id=#{project_to_id}, " +
            "begin_date=#{begin_date}, end_date=#{end_date}, main_project_group_id=#{main_project_group_id} " +
            "WHERE project_id=#{project_id}")
    int updateProject(Project project);

    // 删除项目
    @Delete("DELETE FROM project WHERE project_id=#{project_id}")
    void deleteProject(int projectId);

    // 根据ID获取项目
    @Select("SELECT * FROM project WHERE project_id=#{project_id}")
    Project getProjectById(int projectId);

    // 获取所有项目
    @Select("SELECT * FROM project")
    List<Project> getAllProjects();

//    // 根据项目ID获取关联的任务列表
//    @Select("SELECT * FROM task WHERE project_id=#{projectId}")
//    List<Task> getTasksByProjectId(int projectId);

}

