package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Task;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskMapper {
/*
    private int task_id;
    private String task_name;
    private String task_description;
    private int task_priority;
    private int task_status;
    private Date task_start_date;
    private Date task_end_date;
    private int assignee_id;//负责人id
    private int process_group_id;
    private List<Integer> taskDependency;
    private double budget;
    private int file_id; // 文件id
    private int projectGroup;

 */
    // 插入任务
    @Insert("INSERT INTO Task (task_name, task_description, task_priority, task_status, " +
            "task_start_date, task_end_date, assignee_id, process_group_id, budget, file_id, projectGroup) " +
            "VALUES (#{task_name}, #{task_description}, #{task_priority}, #{task_status}, " +
            "#{task_start_date}, #{task_end_date}, #{assignee_id}, #{process_group_id}, #{budget}, #{file_id}, #{projectGroup})")
    @Options(useGeneratedKeys = true, keyProperty = "task_id")
    void insertTask(Task task);

    // 根据ID获取任务
    @Select("SELECT * FROM Task WHERE task_id = #{taskId}")
    @Results({

    })
    Task getTaskById(int taskId);

    // 更新任务信息
    @Update("UPDATE Task SET task_name=#{task_name}, task_description=#{task_description}, " +
            "task_priority=#{task_priority}, task_status=#{task_status}, " +
            "task_start_date=#{task_start_date}, task_end_date=#{task_end_date}, " +
            "assignee_id=#{assignee_id}, process_group_id=#{process_group_id}, " +
            "budget=#{budget}, file_id=#{file_id}, projectGroup=#{projectGroup} " +
            "WHERE task_id=#{task_id}")
    int updateTask(Task task);

    // 删除任务
    @Delete("DELETE FROM Task WHERE task_id = #{taskId}")
    void deleteTask(int taskId);

    // 获取所有任务
    @Select("SELECT * FROM Task")
    List<Task> getAllTasks();

    // 根据负责人ID获取任务列表
    @Select("SELECT * FROM Task WHERE assignee_id = #{assigneeId}")
    List<Task> getTasksByAssigneeId(int assigneeId);

    // 根据流程组ID获取任务列表
    @Select("SELECT * FROM Task WHERE process_group_id = #{processGroupId}")
    List<Task> getTasksByProcessGroupId(int processGroupId);

    // 根据项目组获取任务列表
    @Select("SELECT * FROM Task WHERE projectGroup = #{projectGroup}")
    List<Task> getTasksByProjectGroup(int projectGroup);
}
