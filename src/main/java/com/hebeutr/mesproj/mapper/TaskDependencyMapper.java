package com.hebeutr.mesproj.mapper;

//import org.apache.ibatis.annotations.Mapper;
import com.hebeutr.mesproj.model.TaskDependency;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskDependencyMapper {

    /**
     * 插入任务依赖关系
     */
    @Insert("INSERT INTO TaskDependency (task_id, dependency_task_id) VALUES (#{task_id}, #{dependency_task_id})")
    @Options(useGeneratedKeys = false)
    void insertTaskDependency(TaskDependency taskDependency);

    /**
     * 根据主任务ID获取所有依赖的任务ID列表
     */
    @Select("SELECT dependency_task_id FROM TaskDependency WHERE task_id = #{taskId}")
    List<Integer> getDependencyTaskIdsByTaskId(int taskId);

    /**
     * 根据依赖任务ID获取所有主任务ID列表
     */
    @Select("SELECT task_id FROM TaskDependency WHERE dependency_task_id = #{dependencyTaskId}")
    List<Integer> getTaskIdsByDependencyTaskId(int dependencyTaskId);

    /**
     * 删除特定任务的所有依赖关系
     */
    @Delete("DELETE FROM TaskDependency WHERE task_id = #{taskId}")
    void deleteDependenciesByTaskId(int taskId);

    /**
     * 删除特定依赖任务的所有关系
     */
    @Delete("DELETE FROM TaskDependency WHERE dependency_task_id = #{dependencyTaskId}")
    void deleteDependenciesByDependencyTaskId(int dependencyTaskId);

}
